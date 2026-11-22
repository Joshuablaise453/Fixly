package com.electrohub.fixly.features.admin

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.core.ui.components.FixlyCard
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.data.model.VerificationStatus
import com.electrohub.fixly.data.model.VerificationSubmission
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.ErrorRed
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun VerificationReviewScreen(
    onBackClick: () -> Unit
) {
    val submissions by MockDataRepository.verificationSubmissionsFlow.collectAsState(initial = emptyList())

    var rejectionDialogSubmissionId by remember { mutableStateOf<String?>(null) }
    var rejectionReasonInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
    ) {
        // Top Header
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
                text = "Verification Officer Workdesk",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )
        }

        if (submissions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No pending provider submissions to review.",
                    fontSize = 14.sp,
                    color = SecondaryText
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(submissions) { sub ->
                    VerificationSubmissionCard(
                        submission = sub,
                        onApprove = {
                            MockDataRepository.reviewVerification(sub.submissionId, isApproved = true)
                        },
                        onReject = {
                            rejectionDialogSubmissionId = sub.submissionId
                        }
                    )
                }
            }
        }
    }

    // Rejection Feedback Reason Dialog
    if (rejectionDialogSubmissionId != null) {
        AlertDialog(
            onDismissRequest = { rejectionDialogSubmissionId = null },
            title = {
                Text(
                    text = "Reject Verification",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ErrorRed
                )
            },
            text = {
                Column {
                    Text(
                        text = "Please specify why this submission is rejected so the provider can rectify and resubmit.",
                        fontSize = 13.sp,
                        color = SecondaryText
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    FixlyTextField(
                        value = rejectionReasonInput,
                        onValueChange = { rejectionReasonInput = it },
                        label = "Rejection Reason",
                        placeholder = "e.g. ID photo is blurry or expired"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val subId = rejectionDialogSubmissionId ?: return@TextButton
                        MockDataRepository.reviewVerification(
                            submissionId = subId,
                            isApproved = false,
                            rejectionReason = rejectionReasonInput.ifBlank { "Document discrepancy" }
                        )
                        rejectionDialogSubmissionId = null
                        rejectionReasonInput = ""
                    }
                ) {
                    Text("Submit Rejection", color = ErrorRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { rejectionDialogSubmissionId = null }) {
                    Text("Cancel", color = SecondaryText)
                }
            }
        )
    }
}

@Composable
fun VerificationSubmissionCard(
    submission: VerificationSubmission,
    onApprove: () -> Unit,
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
                        text = submission.providerName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Text(
                        text = "${submission.businessName} • ${submission.categoryName}",
                        fontSize = 13.sp,
                        color = SecondaryText
                    )
                }

                Box(
                    modifier = Modifier
                        .background(
                            when (submission.status) {
                                VerificationStatus.VERIFIED -> Color(0xFFE8F5E9)
                                VerificationStatus.REJECTED -> Color(0xFFFFEBEE)
                                else -> Color(0xFFFFF7E6)
                            },
                            CircleShape
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = submission.status.name,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = when (submission.status) {
                            VerificationStatus.VERIFIED -> PrimaryGreen
                            VerificationStatus.REJECTED -> ErrorRed
                            else -> DarkTeal
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "National ID: ${submission.nationalIdNumber}",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryText
            )
            if (submission.businessRegNumber.isNotBlank()) {
                Text(
                    text = "Business Reg: ${submission.businessRegNumber}",
                    fontSize = 13.sp,
                    color = SecondaryText
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Submitted Documents (${submission.documents.size}):",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                submission.documents.forEach { doc ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        FaIcon(
                            icon = FaIcons.Lock,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = PrimaryGreen
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${doc.documentType.displayName}: ${doc.fileName} (${doc.fileUrl})",
                            fontSize = 12.sp,
                            color = SecondaryText
                        )
                    }
                }
            }

            if (submission.status == VerificationStatus.PENDING_REVIEW) {
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        FixlyButton(
                            text = "Approve",
                            icon = FaIcons.ShieldCheck,
                            onClick = onApprove
                        )
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        FixlyButton(
                            text = "Reject",
                            variant = com.electrohub.fixly.core.ui.components.FixlyButtonVariant.Secondary,
                            onClick = onReject
                        )
                    }
                }
            }
        }
    }
}
