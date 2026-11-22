package com.electrohub.fixly.data.model

enum class VerificationStatus {
    UNVERIFIED,
    PENDING_REVIEW,
    VERIFIED,
    REJECTED
}

enum class DocumentType(val displayName: String) {
    NATIONAL_ID("National ID / Passport"),
    BUSINESS_LICENSE("Business License / Registration"),
    TRADE_CERTIFICATE("Trade Certificate / Qualification"),
    SELFIE_WITH_ID("Selfie with ID Document")
}

data class VerificationDocument(
    val id: String,
    val documentType: DocumentType,
    val fileName: String,
    val fileUrl: String,
    val fileSizeBytes: Long,
    val uploadedAt: String,
    val isApproved: Boolean = false
)

data class VerificationSubmission(
    val submissionId: String,
    val providerId: String,
    val providerName: String,
    val businessName: String,
    val categoryName: String,
    val nationalIdNumber: String,
    val businessRegNumber: String,
    val documents: List<VerificationDocument>,
    val submittedAt: String,
    val status: VerificationStatus = VerificationStatus.PENDING_REVIEW,
    val rejectionReason: String? = null,
    val reviewedAt: String? = null
)
