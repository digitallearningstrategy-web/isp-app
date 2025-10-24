package com.isp.customer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.isp.customer.data.model.Customer
import com.isp.customer.data.model.RouterSettings
import com.isp.customer.ui.components.ModernCard
import com.isp.customer.ui.theme.*

@Composable
fun SettingsScreen() {
    // Sample data - replace with actual data from ViewModel
    val customer = remember {
        Customer(
            id = "1",
            name = "John Doe",
            email = "john.doe@email.com",
            phone = "+1 234 567 8900",
            address = "123 Main St, City"
        )
    }

    val routerSettings = remember {
        RouterSettings(
            ssid = "MyHomeWiFi",
            password = "********",
            connectedDevices = 8,
            ipAddress = "192.168.1.1",
            macAddress = "00:1B:44:11:3A:B7",
            firmwareVersion = "v2.1.5"
        )
    }

    var showProfileDialog by remember { mutableStateOf(false) }
    var showRouterDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }

        // Profile Header
        item {
            ProfileHeader(customer = customer)
        }

        // Profile Settings Section
        item {
            SettingsSection(title = "Profile Settings") {
                SettingsItem(
                    icon = Icons.Default.Person,
                    title = "Account Information",
                    subtitle = customer.email,
                    onClick = { showProfileDialog = true }
                )
                SettingsItem(
                    icon = Icons.Default.Lock,
                    title = "Privacy & Security",
                    subtitle = "Manage your data and security",
                    onClick = { /* Navigate to privacy settings */ }
                )
                SettingsItem(
                    icon = Icons.Default.Notifications,
                    title = "Notifications",
                    subtitle = "Manage notification preferences",
                    onClick = { /* Navigate to notifications */ },
                    showSwitch = true
                )
            }
        }

        // Router Settings Section
        item {
            SettingsSection(title = "Router Settings") {
                SettingsItem(
                    icon = Icons.Default.Router,
                    title = "WiFi Configuration",
                    subtitle = "SSID: ${routerSettings.ssid}",
                    onClick = { showRouterDialog = true }
                )
                SettingsItem(
                    icon = Icons.Default.Devices,
                    title = "Connected Devices",
                    subtitle = "${routerSettings.connectedDevices} devices connected",
                    onClick = { /* Navigate to devices */ }
                )
                SettingsItem(
                    icon = Icons.Default.NetworkCheck,
                    title = "Network Settings",
                    subtitle = "IP: ${routerSettings.ipAddress}",
                    onClick = { /* Navigate to network settings */ }
                )
            }
        }

        // General Settings Section
        item {
            SettingsSection(title = "General") {
                SettingsItem(
                    icon = Icons.Default.Language,
                    title = "Language",
                    subtitle = "English (US)",
                    onClick = { /* Navigate to language */ }
                )
                SettingsItem(
                    icon = Icons.Default.DarkMode,
                    title = "Dark Mode",
                    subtitle = "Automatically adjust appearance",
                    onClick = { },
                    showSwitch = true
                )
                SettingsItem(
                    icon = Icons.Default.HelpOutline,
                    title = "Help & Support",
                    subtitle = "FAQs and contact support",
                    onClick = { /* Navigate to help */ }
                )
                SettingsItem(
                    icon = Icons.Default.Info,
                    title = "About",
                    subtitle = "Version 1.0.0",
                    onClick = { /* Navigate to about */ }
                )
            }
        }

        // Logout
        item {
            ModernCard(
                modifier = Modifier.fillMaxWidth(),
                elevation = false,
                border = true
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { /* Handle logout */ },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(ErrorRed.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Logout",
                            tint = ErrorRed,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Logout",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = ErrorRed
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    // Dialogs
    if (showProfileDialog) {
        ProfileDialog(
            customer = customer,
            onDismiss = { showProfileDialog = false }
        )
    }

    if (showRouterDialog) {
        RouterDialog(
            routerSettings = routerSettings,
            onDismiss = { showRouterDialog = false }
        )
    }
}

@Composable
fun ProfileHeader(customer: Customer) {
    ModernCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = true
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = customer.name.split(" ").map { it.first() }.take(2).joinToString(""),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = customer.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = customer.email,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Text(
                    text = customer.phone,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextTertiary
                )
            }

            IconButton(onClick = { /* Edit profile */ }) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Profile",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            ),
            color = TextPrimary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        ModernCard(
            modifier = Modifier.fillMaxWidth(),
            elevation = false,
            border = true
        ) {
            Column(content = content)
        }
    }
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    showSwitch: Boolean = false
) {
    var switchState by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }

        if (showSwitch) {
            Switch(
                checked = switchState,
                onCheckedChange = { switchState = it }
            )
        } else {
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = TextTertiary
            )
        }
    }

    if (showSwitch.not()) {
        HorizontalDivider(
            modifier = Modifier.padding(start = 64.dp),
            thickness = 1.dp,
            color = BorderLight.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun ProfileDialog(
    customer: Customer,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Account Information",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfileInfoRow(label = "Name", value = customer.name)
                ProfileInfoRow(label = "Email", value = customer.email)
                ProfileInfoRow(label = "Phone", value = customer.phone)
                ProfileInfoRow(label = "Address", value = customer.address)
                ProfileInfoRow(label = "Customer ID", value = customer.id)
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium
            ),
            color = TextPrimary
        )
    }
}

@Composable
fun RouterDialog(
    routerSettings: RouterSettings,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Router Settings",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfileInfoRow(label = "SSID (Network Name)", value = routerSettings.ssid)
                ProfileInfoRow(label = "Password", value = routerSettings.password)
                ProfileInfoRow(label = "Connected Devices", value = "${routerSettings.connectedDevices}")
                ProfileInfoRow(label = "IP Address", value = routerSettings.ipAddress)
                ProfileInfoRow(label = "MAC Address", value = routerSettings.macAddress)
                ProfileInfoRow(label = "Firmware Version", value = routerSettings.firmwareVersion)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { /* Reboot router */ },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Reboot")
                    }
                    Button(
                        onClick = { /* Change password */ },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Change WiFi")
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
