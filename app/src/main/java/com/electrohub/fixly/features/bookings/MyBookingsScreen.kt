package com.electrohub.fixly.features.bookings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.BookingStatus
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.core.ui.components.FixlyCard
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.core.ui.components.StatusChip
import com.electrohub.fixly.data.model.Booking
import com.electrohub.fixly.data.model.Quotation
import com.electrohub.fixly.data.model.QuotationStatus
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.ErrorRed
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun MyBookingsScreen(
    onNavigateToChat: (String) -> Unit
) {
    val bookings by MockDataRepository.bookings.collectAsState(initial = emptyList())
    val quotations by MockDataRepository.quotationsFlow.collectAsState(initial = emptyList())

    var selectedTab by remember { mutableIntStateOf(0) } // 0: Upcoming, 1: Quotations, 2: History, 3: Cancelled

    var cancellationBookingId by remember { mutableStateOf<String?>(null) }
    var cancellationReasonInput by remember { mutableStateOf("") }

    val filteredBookings = remember(bookings, selectedTab) {
        bookings.filter { bk ->
            when (selectedTab) {
                0 -> bk.status == BookingStatus.Pending || bk.status == BookingStatus.Confirmed || bk.status == BookingStatus.Scheduled || bk.status == BookingStatus.InProgress
                2 -> bk.status == BookingStatus.Completed
                3 -> bk.status == BookingStatus.Cancelled
                else -> false
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
            .padding(top = 16.dp)
    ) {
        Text(
            text = "My Bookings & Quotations",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryText,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Filter Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .background(FixlyWhite, RoundedCornerShape(12.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("Upcoming", "Quotations", "History", "Cancelled").forEachIndexed { index, title ->
                val isSelected = selectedTab == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isSelected) PrimaryGreen else FixlyWhite)
                        .clickable { selectedTab = index }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) FixlyWhite else SecondaryText
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedTab == 1) {
            // Quotations List View
            if (quotations.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No quotation requests submitted.", fontSize = 14.sp, color = SecondaryText)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(quotations) { quote ->
                        QuotationCard(
                            quotation = quote,
                            onAccept = { MockDataRepository.acceptQuotation(quote.id) },
                            onReject = { MockDataRepository.rejectQuotation(quote.id) }
                        )
                    }
                }
            }
        } else {
            // Bookings List View
            if (filteredBookings.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No bookings found in this section.", fontSize = 14.sp, color = SecondaryText)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredBookings) { booking ->
                        BookingItemCard(
                            booking = booking,
                            onChatClick = { onNavigateToChat(booking.providerId) },
                            onCancelClick = { cancellationBookingId = booking.id }
                        )
                    }
                }
            }
        }
    }

    // Cancellation Reason Dialog
    if (cancellationBookingId != null) {
        AlertDialog(
            onDismissRequest = { cancellationBookingId = null },
            title = {
                Text(
                    text = "Cancel Booking",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ErrorRed
                )
            },
            text = {
                Column {
                    Text(
                        text = "Are you sure you want to cancel this booking appointment?",
                        fontSize = 13.sp,
                        color = SecondaryText
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    FixlyTextField(
                        value = cancellationReasonInput,
                        onValueChange = { cancellationReasonInput = it },
                        label = "Reason for Cancellation",
                        placeholder = "e.g. Plans changed or rescheduling"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val bkId = cancellationBookingId ?: return@TextButton
                        MockDataRepository.cancelBooking(bkId, cancellationReasonInput.ifBlank { "Cancelled by user" })
                        cancellationBookingId = null
                        cancellationReasonInput = ""
                    }
                ) {
                    Text("Confirm Cancellation", color = ErrorRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { cancellationBookingId = null }) {
                    Text("Keep Booking", color = SecondaryText)
                }
            }
        )
    }
}

@Composable
fun BookingItemCard(
    booking: Booking,
    onChatClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    FixlyCard {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "${booking.categoryName} - ${booking.serviceTitle}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Text(
                        text = booking.providerName,
                        fontSize = 13.sp,
                        color = SecondaryText,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
                StatusChip(status = booking.status)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "${booking.dateString} • ${booking.timeString}",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryText
            )

            Text(
                text = "Address: ${booking.address}",
                fontSize = 12.sp,
                color = SecondaryText,
                modifier = Modifier.padding(top = 2.dp)
            )

            if (!booking.cancellationReason.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Cancellation Note: ${booking.cancellationReason}",
                    fontSize = 12.sp,
                    color = ErrorRed
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "UGX ${booking.amountUGX}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (booking.status == BookingStatus.Pending || booking.status == BookingStatus.Confirmed || booking.status == BookingStatus.Scheduled) {
                        Box(modifier = Modifier.width(80.dp)) {
                            FixlyButton(
                                text = "Cancel",
                                variant = com.electrohub.fixly.core.ui.components.FixlyButtonVariant.Outline,
                                onClick = onCancelClick
                            )
                        }
                    }

                    Box(modifier = Modifier.width(80.dp)) {
                        FixlyButton(
                            text = "Chat",
                            icon = FaIcons.Messages,
                            onClick = onChatClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuotationCard(
    quotation: Quotation,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    FixlyCard {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Quotation Request",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Text(
                        text = quotation.providerName,
                        fontSize = 13.sp,
                        color = SecondaryText,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .background(
                            when (quotation.status) {
                                QuotationStatus.ACCEPTED -> Color(0xFFE8F5E9)
                                QuotationStatus.REJECTED -> Color(0xFFFFEBEE)
                                QuotationStatus.QUOTATION_SUBMITTED -> Color(0xFFE3F2FD)
                                else -> Color(0xFFFFF7E6)
                            },
                            RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = quotation.status.name,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = when (quotation.status) {
                            QuotationStatus.ACCEPTED -> PrimaryGreen
                            QuotationStatus.REJECTED -> ErrorRed
                            else -> DarkTeal
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Issue: ${quotation.problemDescription}",
                fontSize = 13.sp,
                color = PrimaryText
            )

            if (quotation.proposedPriceUGX > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Quoted Amount: UGX ${quotation.proposedPriceUGX}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
                if (quotation.providerNotes.isNotBlank()) {
                    Text(
                        text = "Notes: ${quotation.providerNotes}",
                        fontSize = 12.sp,
                        color = SecondaryText,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            if (quotation.status == QuotationStatus.QUOTATION_SUBMITTED) {
                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        FixlyButton(
                            text = "Accept Quote",
                            onClick = onAccept
                        )
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        FixlyButton(
                            text = "Decline",
                            variant = com.electrohub.fixly.core.ui.components.FixlyButtonVariant.Outline,
                            onClick = onReject
                        )
                    }
                }
            }
        }
    }
}
