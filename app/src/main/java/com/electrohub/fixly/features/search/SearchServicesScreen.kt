package com.electrohub.fixly.features.search

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.core.ui.components.bouncyClickable
import com.electrohub.fixly.data.model.FilterOptions
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.features.home.ProviderItemCard
import com.electrohub.fixly.ui.theme.BorderColor
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun SearchServicesScreen(
    initialCategoryId: String? = null,
    onNavigateToProviderDetails: (String) -> Unit,
    onBackClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableStateOf(initialCategoryId ?: "all") }
    var filterOptions by remember { mutableStateOf(FilterOptions(categoryId = selectedCategoryId)) }
    var showFilterSheet by remember { mutableStateOf(false) }

    val allCategories = remember {
        listOf(
            com.electrohub.fixly.data.model.ServiceCategory("all", "All Services", FaIcons.Search, 0)
        ) + MockDataRepository.categories
    }

    val filteredProviders = remember(searchQuery, selectedCategoryId, filterOptions) {
        val currentOptions = filterOptions.copy(categoryId = selectedCategoryId)
        MockDataRepository.searchProviders(searchQuery, currentOptions)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE8F5F0),
                        MainBackground,
                        Color(0xFFEFF7F4)
                    )
                )
            )
    ) {
        // Top Header with Filter Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier
                        .size(40.dp)
                        .bouncyClickable { onBackClick() },
                    shape = CircleShape,
                    color = FixlyWhite,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.2f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        FaIcon(
                            icon = FaIcons.ArrowLeft,
                            contentDescription = "Back",
                            modifier = Modifier.size(20.dp),
                            tint = DarkTeal
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Text(
                    text = "Discover Services",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryText,
                    letterSpacing = (-0.5).sp
                )
            }

            // Filter Button
            Surface(
                modifier = Modifier
                    .size(42.dp)
                    .bouncyClickable { showFilterSheet = true },
                shape = RoundedCornerShape(12.dp),
                color = PrimaryGreen,
                shadowElevation = 4.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    FaIcon(
                        icon = FaIcons.Filter,
                        contentDescription = "Filter",
                        modifier = Modifier.size(20.dp),
                        tint = FixlyWhite
                    )
                }
            }
        }

        // Search Input
        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
            FixlyTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = "",
                placeholder = "Search plumbers, electricians, mechanics...",
                leadingIcon = FaIcons.Search
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Category Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(allCategories) { cat ->
                val isSelected = cat.id == selectedCategoryId
                Surface(
                    modifier = Modifier.bouncyClickable { selectedCategoryId = cat.id },
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) PrimaryGreen else FixlyWhite,
                    shadowElevation = if (isSelected) 6.dp else 2.dp,
                    border = BorderStroke(1.dp, if (isSelected) PrimaryGreen else BorderColor)
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = cat.name,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) FixlyWhite else PrimaryText
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Location & Results Summary
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredProviders.size} providers in ${filterOptions.selectedLocation.split(",")[0]}",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = SecondaryText
            )

            Text(
                text = filterOptions.sortOption.displayName,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen,
                modifier = Modifier.clickable { showFilterSheet = true }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (filteredProviders.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No service providers found matching your criteria in ${filterOptions.selectedLocation}. Try adjusting your filters.",
                    fontSize = 14.sp,
                    color = SecondaryText,
                    fontWeight = FontWeight.Medium
                )
            }
        } else {
            // Provider Results List
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredProviders) { provider ->
                    ProviderItemCard(
                        provider = provider,
                        onClick = { onNavigateToProviderDetails(provider.id) }
                    )
                }
            }
        }
    }

    if (showFilterSheet) {
        FilterBottomSheet(
            currentFilter = filterOptions,
            onApplyFilter = { updated ->
                filterOptions = updated
            },
            onDismiss = { showFilterSheet = false }
        )
    }
}
