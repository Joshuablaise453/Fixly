package com.electrohub.fixly.features.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.data.model.FilterOptions
import com.electrohub.fixly.data.model.SortOption
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    currentFilter: FilterOptions,
    onApplyFilter: (FilterOptions) -> Unit,
    onDismiss: () -> Unit
) {
    var verifiedOnly by remember { mutableStateOf(currentFilter.verifiedOnly) }
    var availableTodayOnly by remember { mutableStateOf(currentFilter.availableTodayOnly) }
    var maxDistance by remember { mutableFloatStateOf(currentFilter.maxDistanceKm) }
    var maxPrice by remember { mutableFloatStateOf(currentFilter.maxPriceUGX.toFloat()) }
    var selectedSortOption by remember { mutableStateOf(currentFilter.sortOption) }
    var selectedLocation by remember { mutableStateOf(currentFilter.selectedLocation) }

    val locations = remember { MockDataRepository.availableLocations }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MainBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Filter & Sort Services",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )

                Text(
                    text = "Reset All",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryGreen,
                    modifier = Modifier.clickable {
                        verifiedOnly = false
                        availableTodayOnly = false
                        maxDistance = 25f
                        maxPrice = 200000f
                        selectedSortOption = SortOption.NEAREST
                        selectedLocation = "Kampala, Uganda"
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Location Selector
            Text(
                text = "Target Suburb / Location",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                locations.take(3).forEach { loc ->
                    val isSelected = selectedLocation == loc
                    Box(
                        modifier = Modifier
                            .background(
                                if (isSelected) PrimaryGreen else DarkTeal.copy(alpha = 0.1f),
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { selectedLocation = loc }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = loc.split(",")[0],
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSelected) com.electrohub.fixly.ui.theme.FixlyWhite else PrimaryText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Verification & Availability Toggles
            Text(
                text = "Trust & Availability",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = verifiedOnly,
                    onCheckedChange = { verifiedOnly = it },
                    colors = CheckboxDefaults.colors(checkedColor = PrimaryGreen)
                )
                Text(
                    text = "Verified Professionals Only",
                    fontSize = 14.sp,
                    color = PrimaryText
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = availableTodayOnly,
                    onCheckedChange = { availableTodayOnly = it },
                    colors = CheckboxDefaults.colors(checkedColor = PrimaryGreen)
                )
                Text(
                    text = "Available Today Only",
                    fontSize = 14.sp,
                    color = PrimaryText
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Distance Range Slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Max Distance",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
                Text(
                    text = "${maxDistance.toInt()} km",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }
            Slider(
                value = maxDistance,
                onValueChange = { maxDistance = it },
                valueRange = 1f..30f,
                colors = SliderDefaults.colors(thumbColor = PrimaryGreen, activeTrackColor = PrimaryGreen)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Max Starting Price Slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Max Starting Price",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
                Text(
                    text = "UGX ${maxPrice.toLong()}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }
            Slider(
                value = maxPrice,
                onValueChange = { maxPrice = it },
                valueRange = 30000f..200000f,
                colors = SliderDefaults.colors(thumbColor = PrimaryGreen, activeTrackColor = PrimaryGreen)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Sort Options
            Text(
                text = "Sort Results By",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText
            )

            SortOption.entries.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedSortOption = option }
                        .padding(vertical = 4.dp)
                ) {
                    RadioButton(
                        selected = selectedSortOption == option,
                        onClick = { selectedSortOption = option },
                        colors = RadioButtonDefaults.colors(selectedColor = PrimaryGreen)
                    )
                    Text(
                        text = option.displayName,
                        fontSize = 14.sp,
                        color = PrimaryText
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            FixlyButton(
                text = "Apply Filters",
                onClick = {
                    onApplyFilter(
                        currentFilter.copy(
                            verifiedOnly = verifiedOnly,
                            availableTodayOnly = availableTodayOnly,
                            maxDistanceKm = maxDistance,
                            maxPriceUGX = maxPrice.toLong(),
                            sortOption = selectedSortOption,
                            selectedLocation = selectedLocation
                        )
                    )
                    onDismiss()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
