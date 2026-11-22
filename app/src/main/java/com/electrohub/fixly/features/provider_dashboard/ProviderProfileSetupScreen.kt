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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.electrohub.fixly.core.ui.components.VerifiedBadge
import com.electrohub.fixly.data.model.VerificationStatus
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.ErrorRed
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PendingStatusBg
import com.electrohub.fixly.ui.theme.PendingStatusText
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun ProviderProfileSetupScreen(
    providerId: String = "prov_1",
    onNavigateToVerificationSubmission: () -> Unit,
    onBackClick: () -> Unit
) {
    val provider = remember(providerId) {
        MockDataRepository.providers.find { it.id == providerId } ?: MockDataRepository.providers.first()
    }

    var name by remember { mutableStateOf(provider.name) }
    var businessName by remember { mutableStateOf(provider.businessName) }
    var phone by remember { mutableStateOf(provider.phone) }
    var address by remember { mutableStateOf(provider.address) }
    var aboutText by remember { mutableStateOf(provider.aboutText) }
    var isSaving by remember { mutableStateOf(false) }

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
                text = "Provider Profile & Verification",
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
            // Verification Status Banner
            FixlyCard {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Verification Status",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText
                        )
                        when (provider.verificationStatus) {
                            VerificationStatus.VERIFIED -> VerifiedBadge()
                            VerificationStatus.PENDING_REVIEW -> {
                                Text(
                                    text = "Pending Review",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PendingStatusText,
                                    modifier = Modifier
                                        .background(PendingStatusBg, RoundedCornerShape(12.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            VerificationStatus.REJECTED -> {
                                Text(
                                    text = "Rejected",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ErrorRed,
                                    modifier = Modifier
                                        .background(Color(0xFFFFEBEE), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            VerificationStatus.UNVERIFIED -> {
                                Text(
                                    text = "Unverified",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    modifier = Modifier
                                        .background(Color(0xFFEBF2F0), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    val statusMsg = when (provider.verificationStatus) {
                        VerificationStatus.VERIFIED -> "Your account is verified. You have full access to receive customer bookings."
                        VerificationStatus.PENDING_REVIEW -> "Your identity and business documents are being reviewed by authorized verification officers."
                        VerificationStatus.REJECTED -> "Verification rejected: ${provider.rejectionReason ?: "Document discrepancy"}. Please resubmit."
                        VerificationStatus.UNVERIFIED -> "Verify your profile to gain trust and receive customer booking requests."
                    }

                    Text(
                        text = statusMsg,
                        fontSize = 13.sp,
                        color = SecondaryText,
                        lineHeight = 18.sp
                    )

                    if (provider.verificationStatus == VerificationStatus.UNVERIFIED || provider.verificationStatus == VerificationStatus.REJECTED) {
                        Spacer(modifier = Modifier.height(14.dp))
                        FixlyButton(
                            text = "Submit Verification Documents",
                            icon = FaIcons.ShieldCheck,
                            onClick = onNavigateToVerificationSubmission
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Business Information",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            FixlyTextField(
                value = name,
                onValueChange = { name = it },
                label = "Display Name",
                leadingIcon = FaIcons.User
            )

            Spacer(modifier = Modifier.height(12.dp))

            FixlyTextField(
                value = businessName,
                onValueChange = { businessName = it },
                label = "Registered Business Name",
                leadingIcon = FaIcons.Wrench
            )

            Spacer(modifier = Modifier.height(12.dp))

            FixlyTextField(
                value = phone,
                onValueChange = { phone = it },
                label = "Contact Phone Number",
                leadingIcon = FaIcons.Phone
            )

            Spacer(modifier = Modifier.height(12.dp))

            FixlyTextField(
                value = address,
                onValueChange = { address = it },
                label = "Service Location / Address",
                leadingIcon = FaIcons.MapMarker
            )

            Spacer(modifier = Modifier.height(12.dp))

            FixlyTextField(
                value = aboutText,
                onValueChange = { aboutText = it },
                label = "About / Bio",
                singleLine = false
            )

            Spacer(modifier = Modifier.height(24.dp))

            FixlyButton(
                text = "Save Profile",
                isLoading = isSaving,
                onClick = {
                    isSaving = true
                    MockDataRepository.updateProviderProfile(provider.id, name, businessName, phone, address, aboutText)
                    onBackClick()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
