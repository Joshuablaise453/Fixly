package com.electrohub.fixly.features.provider_dashboard

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electrohub.fixly.R
import com.electrohub.fixly.core.ui.components.FaIcon
import com.electrohub.fixly.core.ui.components.FaIcons
import com.electrohub.fixly.core.ui.components.StatusChip
import com.electrohub.fixly.core.ui.components.VerifiedBadge
import com.electrohub.fixly.core.ui.components.bouncyClickable
import com.electrohub.fixly.data.repository.MockDataRepository
import com.electrohub.fixly.ui.theme.BorderColor
import com.electrohub.fixly.ui.theme.DarkTeal
import com.electrohub.fixly.ui.theme.FixlyWhite
import com.electrohub.fixly.ui.theme.MainBackground
import com.electrohub.fixly.ui.theme.PrimaryGreen
import com.electrohub.fixly.ui.theme.PrimaryText
import com.electrohub.fixly.ui.theme.SecondaryText

@Composable
fun ProviderDashboardScreen(
    onNavigateToEarnings: () -> Unit,
    onNavigateToSchedule: () -> Unit,
    onNavigateToServices: () -> Unit,
    onNavigateToAvailability: () -> Unit,
    onNavigateToPortfolio: () -> Unit,
    onNavigateToTeam: () -> Unit,
    onNavigateToProfileSetup: () -> Unit,
    onNavigateToChat: (String) -> Unit
) {
    val provider = remember { MockDataRepository.providers.first() }

    val infiniteTransition = rememberInfiniteTransition(label = "dashGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dashAlpha"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE5F5EF),
                        MainBackground,
                        Color(0xFFEEF7F3)
                    )
                )
            )
            .padding(top = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Title Row with Fixly Logo
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Provider Dashboard",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryText,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = "Overview & Incoming Bookings",
                    fontSize = 12.sp,
                    color = SecondaryText
                )
            }

            Surface(
                modifier = Modifier.size(42.dp),
                shape = CircleShape,
                color = FixlyWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.3f))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(id = R.drawable.fixly),
                        contentDescription = "Fixly Logo",
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Provider Header Card with Glowing Ambient Light
        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                PrimaryGreen.copy(alpha = glowAlpha * 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = DarkTeal,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.4f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(DarkTeal, Color(0xFF0A4855))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(56.dp),
                            shape = CircleShape,
                            color = FixlyWhite,
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                FaIcon(
                                    icon = FaIcons.Wrench,
                                    contentDescription = null,
                                    modifier = Modifier.size(28.dp),
                                    tint = PrimaryGreen
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = provider.name,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = FixlyWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                VerifiedBadge()
                            }
                            Text(
                                text = provider.categoryName,
                                fontSize = 13.sp,
                                color = FixlyWhite.copy(alpha = 0.85f),
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Glowing Metric Cards (Today's Bookings & Earnings)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .bouncyClickable { onNavigateToSchedule() },
                shape = RoundedCornerShape(18.dp),
                color = FixlyWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Today's Bookings",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SecondaryText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "5",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryGreen
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .weight(1f)
                    .bouncyClickable { onNavigateToEarnings() },
                shape = RoundedCornerShape(18.dp),
                color = FixlyWhite,
                shadowElevation = 4.dp,
                border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Weekly Earnings",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SecondaryText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "UGX 780,000",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryGreen,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Quick Actions Grid with Glowing Icons
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProviderQuickAction("Bookings", FaIcons.Bookings, onNavigateToSchedule)
                ProviderQuickAction("Services", FaIcons.Wrench, onNavigateToServices)
                ProviderQuickAction("Schedule", FaIcons.Clock, onNavigateToAvailability)
                ProviderQuickAction("Earnings", FaIcons.Wallet, onNavigateToEarnings)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProviderQuickAction("Portfolio", FaIcons.Dashboard, onNavigateToPortfolio)
                ProviderQuickAction("Team", FaIcons.User, onNavigateToTeam)
                ProviderQuickAction("Verification", FaIcons.ShieldCheck, onNavigateToProfileSetup)
                ProviderQuickAction("Reports", FaIcons.Dashboard) { }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Recent Incoming Requests Section
        Text(
            text = "Recent Incoming Bookings",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PrimaryText,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IncomingBookingCard(
                serviceTitle = "Leak Repair",
                customerName = "John Mwangi",
                dateTime = "Mon, 26 May • 10:00 AM",
                status = com.electrohub.fixly.core.ui.components.BookingStatus.Pending,
                onClick = { onNavigateToChat(provider.id) }
            )

            IncomingBookingCard(
                serviceTitle = "Pipe Installation",
                customerName = "Sarah K.",
                dateTime = "Fri, 23 May • 03:00 PM",
                status = com.electrohub.fixly.core.ui.components.BookingStatus.Confirmed,
                onClick = { onNavigateToChat(provider.id) }
            )
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
private fun ProviderQuickAction(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.bouncyClickable { onClick() }
    ) {
        Surface(
            modifier = Modifier.size(52.dp),
            shape = RoundedCornerShape(14.dp),
            color = FixlyWhite,
            shadowElevation = 3.dp,
            border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.2f))
        ) {
            Box(contentAlignment = Alignment.Center) {
                FaIcon(
                    icon = icon,
                    contentDescription = label,
                    modifier = Modifier.size(24.dp),
                    tint = PrimaryGreen
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = PrimaryText
        )
    }
}

@Composable
private fun IncomingBookingCard(
    serviceTitle: String,
    customerName: String,
    dateTime: String,
    status: com.electrohub.fixly.core.ui.components.BookingStatus,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = FixlyWhite,
        shadowElevation = 3.dp,
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$serviceTitle • $customerName",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = dateTime,
                    fontSize = 12.sp,
                    color = SecondaryText,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            StatusChip(status = status)
        }
    }
}
