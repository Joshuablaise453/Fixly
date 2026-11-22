package com.electrohub.fixly.data.model

enum class QuotationStatus {
    PENDING_PROVIDER_QUOTE,
    QUOTATION_SUBMITTED,
    ACCEPTED,
    REJECTED
}

data class Quotation(
    val id: String,
    val bookingId: String? = null,
    val providerId: String,
    val providerName: String,
    val customerId: String,
    val customerName: String,
    val categoryName: String,
    val problemDescription: String,
    val preferredDate: String,
    val preferredTimeSlot: String,
    val address: String,
    val proposedPriceUGX: Long = 0L,
    val providerNotes: String = "",
    val validityDate: String = "",
    val status: QuotationStatus = QuotationStatus.PENDING_PROVIDER_QUOTE,
    val createdAt: String = "Today"
)
