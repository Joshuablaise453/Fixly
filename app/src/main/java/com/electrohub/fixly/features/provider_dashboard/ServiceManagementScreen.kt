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
import com.electrohub.fixly.data.model.ServiceItem
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.ErrorRed
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun ServiceManagementScreen(
    providerId: String = "prov_1",
    onBackClick: () -> Unit
) {
    val providers by MockDataRepository.providersFlow.collectAsState(initial = emptyList())
    val provider = remember(providers, providerId) {
        providers.find { it.id == providerId } ?: providers.first()
    }

    var showAddDialog by remember { mutableStateOf(false) }
    var serviceNameInput by remember { mutableStateOf("") }
    var serviceDescInput by remember { mutableStateOf("") }
    var servicePriceInput by remember { mutableStateOf("") }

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
                    text = "Services & Pricing",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            }

            Box(modifier = Modifier.width(110.dp)) {
                FixlyButton(
                    text = "+ Service",
                    icon = FaIcons.Plus,
                    onClick = { showAddDialog = true }
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(provider.services) { service ->
                FixlyCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = service.name,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryText
                            )
                            Text(
                                text = service.description,
                                fontSize = 13.sp,
                                color = SecondaryText,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            Text(
                                text = "UGX ${service.priceUGX}",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryGreen,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }

                        FaIcon(
                            icon = FaIcons.Plus,
                            contentDescription = "Delete",
                            modifier = Modifier
                                .size(22.dp)
                                .clickable {
                                    MockDataRepository.deleteProviderService(provider.id, service.id)
                                },
                            tint = ErrorRed
                        )
                    }
                }
            }
        }
    }

    // Add Service Modal Dialog
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    text = "Add New Service Package",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    FixlyTextField(
                        value = serviceNameInput,
                        onValueChange = { serviceNameInput = it },
                        label = "Service Title",
                        placeholder = "e.g. Geyser Maintenance"
                    )
                    FixlyTextField(
                        value = serviceDescInput,
                        onValueChange = { serviceDescInput = it },
                        label = "Description",
                        placeholder = "Brief scope of work"
                    )
                    FixlyTextField(
                        value = servicePriceInput,
                        onValueChange = { servicePriceInput = it },
                        label = "Price in UGX",
                        placeholder = "50000"
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val price = servicePriceInput.toLongOrNull() ?: 50000L
                        if (serviceNameInput.isNotBlank()) {
                            val newService = ServiceItem(
                                id = "srv_${System.currentTimeMillis()}",
                                name = serviceNameInput,
                                description = serviceDescInput,
                                priceUGX = price
                            )
                            MockDataRepository.addProviderService(provider.id, newService)
                            showAddDialog = false
                            serviceNameInput = ""
                            serviceDescInput = ""
                            servicePriceInput = ""
                        }
                    }
                ) {
                    Text("Add Package", color = PrimaryGreen, fontWeight = FontWeight.Bold)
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
