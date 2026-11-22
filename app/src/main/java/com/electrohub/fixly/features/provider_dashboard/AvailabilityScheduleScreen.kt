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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.electrohub.fixly.data.model.ProviderAvailability
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun AvailabilityScheduleScreen(
    providerId: String = "prov_1",
    onBackClick: () -> Unit
) {
    val providers by MockDataRepository.providersFlow.collectAsState(initial = emptyList())
    val provider = remember(providers, providerId) {
        providers.find { it.id == providerId } ?: providers.first()
    }

    var selectedAvailability by remember { mutableStateOf(provider.availability) }
    var workingHoursInput by remember { mutableStateOf(provider.workingHours) }
    var isSaving by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBackground)
    ) {
        // Header Bar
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
                text = "Availability & Schedule",
                fontSize = 20.sp,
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
            Text(
                text = "Current Work Availability State",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ProviderAvailability.entries.forEach { avail ->
                    val isSelected = selectedAvailability == avail
                    FixlyCard(
                        onClick = { selectedAvailability = avail },
                        backgroundColor = if (isSelected) com.electrohub.fixly.ui.theme.ConfirmedStatusBg else FixlyWhite
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = avail.displayName,
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = PrimaryText
                            )
                            if (isSelected) {
                                FaIcon(
                                    icon = FaIcons.ShieldCheck,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = PrimaryGreen
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            FixlyTextField(
                value = workingHoursInput,
                onValueChange = { workingHoursInput = it },
                label = "Operating Hours & Days",
                placeholder = "Mon - Sat: 8:00 AM - 6:00 PM",
                leadingIcon = FaIcons.Clock
            )

            Spacer(modifier = Modifier.height(24.dp))

            FixlyButton(
                text = "Save Schedule",
                isLoading = isSaving,
                onClick = {
                    isSaving = true
                    MockDataRepository.updateProviderAvailability(provider.id, selectedAvailability, workingHoursInput)
                    onBackClick()
                }
            )
        }
    }
}
