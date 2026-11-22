import * as functions from "firebase-functions";
import * as admin from "firebase-admin";

admin.initializeApp();
const db = admin.firestore();

/**
 * Trusted Backend Function: Create Booking with Conflict Check
 */
export const createBooking = functions.https.onCall(async (data, context) => {
  if (!context.auth) {
    throw new functions.https.HttpsError("unauthenticated", "User must be authenticated.");
  }

  const { providerId, dateString, timeString, serviceTitle, address, amountUGX, notes } = data;

  if (!providerId || !dateString || !timeString || !amountUGX) {
    throw new functions.https.HttpsError("invalid-argument", "Missing required booking details.");
  }

  // 1. Conflict Check: Verify no existing active booking for same provider, date, & time slot
  const conflictSnapshot = await db
    .collection("bookings")
    .where("providerId", "==", providerId)
    .where("dateString", "==", dateString)
    .where("timeString", "==", timeString)
    .where("status", "in", ["Pending", "Confirmed", "Scheduled", "InProgress"])
    .get();

  if (!conflictSnapshot.empty) {
    throw new functions.https.HttpsError(
      "already-exists",
      `Scheduling conflict: Provider is already booked for ${dateString} at ${timeString}. Please choose another time slot.`
    );
  }

  // 2. Create Booking Document
  const bookingRef = db.collection("bookings").doc();
  const newBooking = {
    id: bookingRef.id,
    customerId: context.auth.uid,
    providerId,
    serviceTitle,
    dateString,
    timeString,
    status: "Pending",
    address,
    amountUGX,
    notes: notes || "",
    createdAt: admin.firestore.FieldValue.serverTimestamp()
  };

  await bookingRef.set(newBooking);

  return { success: true, bookingId: bookingRef.id };
});

/**
 * Trusted Backend Function: Enforce Valid Booking Status Transitions
 */
export const updateBookingStatus = functions.https.onCall(async (data, context) => {
  if (!context.auth) {
    throw new functions.https.HttpsError("unauthenticated", "User must be authenticated.");
  }

  const { bookingId, newStatus } = data;
  const bookingRef = db.collection("bookings").doc(bookingId);
  const doc = await bookingRef.get();

  if (!doc.exists) {
    throw new functions.https.HttpsError("not-found", "Booking does not exist.");
  }

  const booking = doc.data()!;
  const currentStatus = booking.status;

  // Enforce valid state machine transitions
  const validTransitions: { [key: string]: string[] } = {
    Pending: ["Confirmed", "Cancelled"],
    Confirmed: ["Scheduled", "InProgress", "Cancelled"],
    Scheduled: ["InProgress", "Cancelled"],
    InProgress: ["AwaitingConfirmation", "Completed"],
    AwaitingConfirmation: ["Completed", "Disputed"]
  };

  const allowed = validTransitions[currentStatus] || [];
  if (!allowed.includes(newStatus)) {
    throw new functions.https.HttpsError(
      "failed-precondition",
      `Invalid status transition from '${currentStatus}' to '${newStatus}'.`
    );
  }

  await bookingRef.update({
    status: newStatus,
    updatedAt: admin.firestore.FieldValue.serverTimestamp()
  });

  return { success: true, newStatus };
});

/**
 * Trusted Backend Function: Cancel Booking
 */
export const cancelBooking = functions.https.onCall(async (data, context) => {
  if (!context.auth) {
    throw new functions.https.HttpsError("unauthenticated", "User must be authenticated.");
  }

  const { bookingId, cancellationReason } = data;
  const bookingRef = db.collection("bookings").doc(bookingId);
  const doc = await bookingRef.get();

  if (!doc.exists) {
    throw new functions.https.HttpsError("not-found", "Booking does not exist.");
  }

  const booking = doc.data()!;
  if (["Completed", "Cancelled"].includes(booking.status)) {
    throw new functions.https.HttpsError(
      "failed-precondition",
      `Cannot cancel a booking that is already ${booking.status}.`
    );
  }

  await bookingRef.update({
    status: "Cancelled",
    cancellationReason: cancellationReason || "Cancelled by user",
    cancelledAt: admin.firestore.FieldValue.serverTimestamp()
  });

  return { success: true };
});

/**
 * Firestore Trigger: Dispatch FCM Push Notification on New Message
 */
export const onNewMessageSent = functions.firestore
  .document("conversations/{conversationId}/messages/{messageId}")
  .onCreate(async (snapshot, context) => {
    const message = snapshot.data();
    if (!message) return;

    const conversationId = context.params.conversationId;
    const conversationDoc = await db.collection("conversations").doc(conversationId).get();
    if (!conversationDoc.exists) return;

    const conversation = conversationDoc.data()!;
    const recipientId = message.senderId === conversation.customerId ? conversation.providerId : conversation.customerId;

    const userDoc = await db.collection("users").doc(recipientId).get();
    if (!userDoc.exists) return;

    const fcmToken = userDoc.data()?.fcmToken;
    if (!fcmToken) return;

    const payload: admin.messaging.MessagingPayload = {
      notification: {
        title: `Message from ${message.senderName}`,
        body: message.text,
        clickAction: "FLUTTER_NOTIFICATION_CLICK"
      },
      data: {
        type: "Message",
        target_screen: "chat",
        provider_id: conversation.providerId
      }
    };

    await admin.messaging().sendToDevice(fcmToken, payload);
  });

/**
 * Scheduled Cloud Function: Dispatch Booking Appointment Reminders
 */
export const sendBookingReminderNotifications = functions.pubsub
  .schedule("0 8 * * *") // Daily at 8 AM
  .timeZone("Africa/Kampala")
  .onRun(async (context) => {
    const tomorrowStr = "Tomorrow";
    const bookingsSnapshot = await db
      .collection("bookings")
      .where("status", "in", ["Confirmed", "Scheduled"])
      .where("dateString", "==", tomorrowStr)
      .get();

    for (const doc of bookingsSnapshot.docs) {
      const bk = doc.data();
      const customerDoc = await db.collection("users").doc(bk.customerId).get();
      const fcmToken = customerDoc.data()?.fcmToken;

      if (fcmToken) {
        const payload: admin.messaging.MessagingPayload = {
          notification: {
            title: "Appointment Reminder",
            body: `Reminder: Your appointment with ${bk.providerName} is scheduled for tomorrow at ${bk.timeString}.`,
            clickAction: "FLUTTER_NOTIFICATION_CLICK"
          },
          data: {
            type: "Reminder",
            target_screen: "bookings",
            booking_id: bk.id
          }
        };

        await admin.messaging().sendToDevice(fcmToken, payload);
      }
    }
  });
