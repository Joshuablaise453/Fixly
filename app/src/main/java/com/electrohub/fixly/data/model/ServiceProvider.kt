package com.electrohub.fixly.data.model

data class ServiceItem(
    val id: String,
    val name: String,
    val description: String,
    val priceUGX: Long
)

data class ServiceProvider(
    val id: String,
    val name: String,
    val businessName: String,
    val categoryId: String,
    val categoryName: String,
    val rating: Double,
    val reviewCount: Int,
    val isVerified: Boolean,
    val verificationStatus: VerificationStatus = if (isVerified) VerificationStatus.VERIFIED else VerificationStatus.UNVERIFIED,
    val rejectionReason: String? = null,
    val distanceKm: Double,
    val startingPriceUGX: Long,
    val imageUrl: String = "",
    val phone: String,
    val address: String,
    val aboutText: String,
    val availability: ProviderAvailability = ProviderAvailability.AVAILABLE_TODAY,
    val workingHours: String = "Mon - Sat: 8:00 AM - 6:00 PM",
    val serviceArea: String = "Kampala Central, Kololo, Kisementi, Ntinda, Nakawa",
    val portfolioImages: List<String> = emptyList(),
    val reviews: List<Review> = emptyList(),
    val nationalIdNumber: String = "",
    val businessRegNumber: String = "",
    val verificationDocuments: List<VerificationDocument> = emptyList(),
    val services: List<ServiceItem> = emptyList(),
    val technicians: List<Technician> = emptyList()
)
