package com.isp.customer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.isp.customer.ui.theme.*

@Composable
fun DrawerContent(
    onCloseDrawer: () -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.width(300.dp),
        drawerContainerColor = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Profile Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "JD",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "John Doe",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = TextPrimary
                    )
                    Text(
                        text = "View Profile",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Divider(color = BorderLight)
            Spacer(modifier = Modifier.height(16.dp))

            // Menu Items
            DrawerMenuItem(
                icon = Icons.Default.Dashboard,
                title = "Dashboard",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.Speed,
                title = "Speed Test",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.SupportAgent,
                title = "My Tickets",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.History,
                title = "Usage History",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.Upgrade,
                title = "Upgrade Plan",
                onClick = onCloseDrawer
            )

            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = BorderLight)
            Spacer(modifier = Modifier.height(16.dp))

            DrawerMenuItem(
                icon = Icons.Default.ContactSupport,
                title = "Contact Support",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.Share,
                title = "Refer a Friend",
                onClick = onCloseDrawer
            )
            DrawerMenuItem(
                icon = Icons.Default.Star,
                title = "Rate Us",
                onClick = onCloseDrawer
            )

            Spacer(modifier = Modifier.weight(1f))

            // App Version
            Text(
                text = "ISP Customer v1.0.0",
                style = MaterialTheme.typography.bodySmall,
                color = TextTertiary,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }
    }
}

@Composable
fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.background
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = TextSecondary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = TextPrimary
            )
        }
    }
}
