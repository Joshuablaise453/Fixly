package com.electrohub.fixly.features.home

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.FixlyButton
import com.electrohub.fixly.core.ui.components.FixlyCard
import com.electrohub.fixly.core.ui.components.FixlyTextField
import com.electrohub.fixly.core.ui.components.RatingBadge
import com.electrohub.fixly.core.ui.components.VerifiedBadge
import com.electrohub.fixly.core.ui.components.bouncyClickable
import com.electrohub.fixly.data.model.ServiceProvider
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.BorderColor
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun HomeScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToProviderDetails: (String) -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToCategory: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val categories = remember { MockDataRepository.categories }
    val topProviders = remember { MockDataRepository.providers }

    val infiniteTransition = rememberInfiniteTransition(label = "homeGlow")
    val heroGlowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heroGlow"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFEAF5F1),
                        MainBackground,
                        Color(0xFFF2F8F5)
                    )
                )
            )
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Location Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.bouncyClickable { /* Location change */ }
            ) {
                Surface(
                    shape = CircleShape,
                    color = PrimaryGreen.copy(alpha = 0.12f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        FaIcon(
                            icon = FaIcons.MapMarker,
                            contentDescription = "Location",
                            modifier = Modifier.size(18.dp),
                            tint = PrimaryGreen
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Kampala, Uganda",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryText
                    )
                    Text(
                        text = "Current location",
                        fontSize = 11.sp,
                        color = SecondaryText
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                FaIcon(
                    icon = FaIcons.ChevronRight,
                    contentDescription = "Select",
                    modifier = Modifier.size(12.dp),
                    tint = SecondaryText
                )
            }

            // Bell Notifications Icon with Glow
            Surface(
                shape = CircleShape,
                color = FixlyWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.2f)),
                modifier = Modifier
                    .size(42.dp)
                    .bouncyClickable { onNavigateToNotifications() }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    FaIcon(
                        icon = FaIcons.Bell,
                        contentDescription = "Notifications",
                        modifier = Modifier.size(20.dp),
                        tint = DarkTeal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Glowing Super Modern Hero Banner Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            // Ambient Radial Green Glow Effect Behind Hero Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                PrimaryGreen.copy(alpha = heroGlowAlpha * 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = DarkTeal,
                shadowElevation = 10.dp,
                border = BorderStroke(1.dp, Brush.horizontalGradient(listOf(PrimaryGreen, PrimaryGreen.copy(alpha = 0.3f))))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    DarkTeal,
                                    Color(0xFF0C4E5C)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = PrimaryGreen.copy(alpha = 0.25f),
                                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = "⚡ FAST & RELIABLE",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = FixlyWhite,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Need a Service?",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = FixlyWhite
                            )

                            Text(
                                text = "Certified & background-checked experts near you.",
                                fontSize = 12.sp,
                                color = FixlyWhite.copy(alpha = 0.85f),
                                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                            )

                            Box(
                                modifier = Modifier
                                    .width(130.dp)
                                    .bouncyClickable { onNavigateToSearch() }
                            ) {
                                FixlyButton(
                                    text = "Book Now",
                                    height = 42.dp,
                                    onClick = { onNavigateToSearch() }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Icon Container with Outer Glowing Ring
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(PrimaryGreen.copy(alpha = 0.3f))
                            )
                            Surface(
                                modifier = Modifier.size(64.dp),
                                shape = CircleShape,
                                color = PrimaryGreen,
                                shadowElevation = 6.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    FaIcon(
                                        icon = FaIcons.Wrench,
                                        contentDescription = null,
                                        modifier = Modifier.size(32.dp),
                                        tint = FixlyWhite
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Search Bar Input
        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
            FixlyTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    if (it.isNotBlank()) onNavigateToSearch()
                },
                label = "",
                placeholder = "Search plumbers, electricians, mechanics...",
                leadingIcon = FaIcons.Search
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Categories Row
        Text(
            text = "Categories",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PrimaryText,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categories) { category ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .bouncyClickable { onNavigateToCategory(category.id) }
                        .padding(4.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(60.dp),
                        shape = CircleShape,
                        color = FixlyWhite,
                        shadowElevation = 4.dp,
                        border = BorderStroke(1.5.dp, PrimaryGreen.copy(alpha = 0.2f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            FaIcon(
                                icon = category.icon,
                                contentDescription = category.name,
                                modifier = Modifier.size(26.dp),
                                tint = PrimaryGreen
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = category.name,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Top Rated Providers Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Top Rated Providers",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PrimaryText
            )
            Text(
                text = "See All >",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen,
                modifier = Modifier.bouncyClickable { onNavigateToSearch() }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            topProviders.forEach { provider ->
                ProviderItemCard(
                    provider = provider,
                    onClick = { onNavigateToProviderDetails(provider.id) }
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

/**
 * Modern, Responsive Provider Card component.
 * Guaranteed to NEVER wrap badge into a vertical string or truncate "Book" to "Boo" on narrow resolutions.
 */
@Composable
fun ProviderItemCard(
    provider: ServiceProvider,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = FixlyWhite,
        shadowElevation = 3.dp,
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // User Avatar Box
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFEBF5F1),
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    FaIcon(
                        icon = FaIcons.User,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp),
                        tint = DarkTeal
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Information Center Section
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = provider.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )

                    if (provider.isVerified) {
                        VerifiedBadge()
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                RatingBadge(rating = provider.rating, reviewCount = provider.reviewCount)

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "From UGX ${provider.startingPriceUGX} • ${provider.distanceKm} km",
                    fontSize = 12.sp,
                    color = SecondaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Action Button - Auto-adjusts padding & width dynamically
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = PrimaryGreen,
                shadowElevation = 2.dp,
                modifier = Modifier.height(38.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Book",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = FixlyWhite,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    com.electrohub.fixly.ui.theme.FixlyTheme {
        HomeScreen(
            onNavigateToSearch = {},
            onNavigateToProviderDetails = {},
            onNavigateToNotifications = {},
            onNavigateToCategory = {}
        )
    }
}
