package com.electrohub.fixly.features.provider_dashboard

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.core.ui.components.FixlyCard
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.data.model.DocumentType
import com.electrohub.fixly.data.model.VerificationDocument
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.ErrorRed
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun VerificationSubmissionScreen(
    providerId: String = "prov_3",
    onSubmissionComplete: () -> Unit,
    onBackClick: () -> Unit
) {
    var nationalIdNumber by remember { mutableStateOf("") }
    var businessRegNumber by remember { mutableStateOf("") }

    val uploadedDocs = remember {
        mutableStateListOf(
            VerificationDocument(
                id = "doc_101",
                documentType = DocumentType.NATIONAL_ID,
                fileName = "national_identity_card.pdf",
                fileUrl = "verification_docs/$providerId/national_identity_card.pdf",
                fileSizeBytes = 1240000,
                uploadedAt = "Today"
            )
        )
    }

    var nationalIdError by remember { mutableStateOf<String?>(null) }
    var isSubmitting by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(FixlyWhite)
                    .clickable { onBackClick() },
                contentAlignment = Alignment.Center
            ) {
                FaIcon(
                    icon = FaIcons.ArrowLeft,
                    contentDescription = "Back",
                    modifier = Modifier.size(20.dp),
                    tint = DarkTeal
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Provider Identity Verification",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            FixlyCard(backgroundColor = DarkTeal) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        FaIcon(
                            icon = FaIcons.ShieldCheck,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp),
                            tint = FixlyWhite
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Restricted Document Vault",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = FixlyWhite
                        )
                    }
                    Text(
                        text = "All verification files are securely encrypted and stored in Cloud Storage under restricted path verification_docs/{providerId}/.",
                        fontSize = 12.sp,
                        color = FixlyWhite.copy(alpha = 0.85f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            FixlyTextField(
                value = nationalIdNumber,
                onValueChange = {
                    nationalIdNumber = it
                    nationalIdError = null
                },
                label = "National ID / Passport Number",
                placeholder = "CM91234567890X",
                errorMessage = nationalIdError
            )

            Spacer(modifier = Modifier.height(14.dp))

            FixlyTextField(
                value = businessRegNumber,
                onValueChange = { businessRegNumber = it },
                label = "Business Registration Number (Optional)",
                placeholder = "UG-BUS-2024-XXXX"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Verification Documents Upload",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Uploaded Documents List
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                uploadedDocs.forEach { doc ->
                    FixlyCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                FaIcon(
                                    icon = FaIcons.Lock,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = PrimaryGreen
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = doc.documentType.displayName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryText
                                    )
                                    Text(
                                        text = "${doc.fileName} • ${(doc.fileSizeBytes / 1024)} KB",
                                        fontSize = 11.sp,
                                        color = SecondaryText
                                    )
                                    Text(
                                        text = doc.fileUrl,
                                        fontSize = 10.sp,
                                        color = DarkTeal
                                    )
                                }
                            }

                            FaIcon(
                                icon = FaIcons.Plus,
                                contentDescription = "Remove",
                                modifier = Modifier
                                    .size(20.dp)
                                    .clickable { uploadedDocs.remove(doc) },
                                tint = ErrorRed
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Trigger buttons to attach document types
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    FixlyButton(
                        text = "+ Business License",
                        variant = com.electrohub.fixly.core.ui.components.FixlyButtonVariant.Outline,
                        onClick = {
                            uploadedDocs.add(
                                VerificationDocument(
                                    id = "doc_${System.currentTimeMillis()}",
                                    documentType = DocumentType.BUSINESS_LICENSE,
                                    fileName = "business_license_certificate.pdf",
                                    fileUrl = "verification_docs/$providerId/business_license_certificate.pdf",
                                    fileSizeBytes = 2048000,
                                    uploadedAt = "Just now"
                                )
                            )
                        }
                    )
                }

                Box(modifier = Modifier.weight(1f)) {
                    FixlyButton(
                        text = "+ Selfie with ID",
                        variant = com.electrohub.fixly.core.ui.components.FixlyButtonVariant.Outline,
                        onClick = {
                            uploadedDocs.add(
                                VerificationDocument(
                                    id = "doc_${System.currentTimeMillis()}",
                                    documentType = DocumentType.SELFIE_WITH_ID,
                                    fileName = "selfie_verification_photo.jpg",
                                    fileUrl = "verification_docs/$providerId/selfie_verification_photo.jpg",
                                    fileSizeBytes = 1800000,
                                    uploadedAt = "Just now"
                                )
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            FixlyButton(
                text = "Submit Verification for Approval",
                isLoading = isSubmitting,
                onClick = {
                    if (nationalIdNumber.isBlank()) {
                        nationalIdError = "Please enter your National ID / Passport number"
                    } else {
                        isSubmitting = true
                        MockDataRepository.submitProviderVerification(
                            providerId = providerId,
                            nationalId = nationalIdNumber,
                            businessReg = businessRegNumber,
                            documents = uploadedDocs.toList()
                        )
                        onSubmissionComplete()
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
