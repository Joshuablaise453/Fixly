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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.core.ui.components.FixlyCard
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.data.model.Technician
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.ConfirmedStatusBg
import com.electrohub.fixly.ui.theme.ConfirmedStatusText
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun TeamManagementScreen(
    providerId: String = "prov_1",
    onBackClick: () -> Unit
) {
    val providers by MockDataRepository.providersFlow.collectAsState(initial = emptyList())
    val provider = remember(providers, providerId) {
        providers.find { it.id == providerId } ?: providers.first()
    }

    var showAddDialog by remember { mutableStateOf(false) }
    var techNameInput by remember { mutableStateOf("") }
    var techPhoneInput by remember { mutableStateOf("") }
    var techRoleInput by remember { mutableStateOf("") }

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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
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
                    text = "Team & Technicians",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            }

            Box(modifier = Modifier.width(120.dp)) {
                FixlyButton(
                    text = "+ Technician",
                    icon = FaIcons.Plus,
                    onClick = { showAddDialog = true }
                )
            }
        }

        if (provider.technicians.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No team members / technicians added yet.",
                    fontSize = 14.sp,
                    color = SecondaryText
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(provider.technicians) { tech ->
                    FixlyCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(DarkTeal),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FaIcon(
                                        icon = FaIcons.User,
                                        contentDescription = null,
                                        modifier = Modifier.size(22.dp),
                                        tint = FixlyWhite
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = tech.name,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryText
                                    )
                                    Text(
                                        text = "${tech.role} • ${tech.phone}",
                                        fontSize = 12.sp,
                                        color = SecondaryText,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .background(ConfirmedStatusBg, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${tech.assignedJobCount} Jobs",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ConfirmedStatusText
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    text = "Add Team Technician",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    FixlyTextField(
                        value = techNameInput,
                        onValueChange = { techNameInput = it },
                        label = "Technician Full Name",
                        placeholder = "Moses Ouma"
                    )
                    FixlyTextField(
                        value = techPhoneInput,
                        onValueChange = { techPhoneInput = it },
                        label = "Phone Number",
                        placeholder = "+256 770 000 000"
                    )
                    FixlyTextField(
                        value = techRoleInput,
                        onValueChange = { techRoleInput = it },
                        label = "Role / Specialization",
                        placeholder = "e.g. Master Plumber"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (techNameInput.isNotBlank()) {
                            val newTech = Technician(
                                id = "tech_${System.currentTimeMillis()}",
                                name = techNameInput,
                                phone = techPhoneInput,
                                role = techRoleInput.ifBlank { "Certified Technician" },
                                assignedJobCount = 0,
                                isAvailable = true
                            )
                            MockDataRepository.addTechnician(provider.id, newTech)
                            showAddDialog = false
                            techNameInput = ""
                            techPhoneInput = ""
                            techRoleInput = ""
                        }
                    }
                ) {
                    Text("Add Member", color = PrimaryGreen, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = SecondaryText)
                }
            }
        )
    }
}
