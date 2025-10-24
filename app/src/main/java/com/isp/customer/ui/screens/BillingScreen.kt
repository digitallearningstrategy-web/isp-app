package com.isp.customer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.isp.customer.data.model.BillingHistory
import com.isp.customer.data.model.BillingStatus
import com.isp.customer.ui.components.ModernCard
import com.isp.customer.ui.components.PrimaryButton
import com.isp.customer.ui.theme.*

@Composable
fun BillingScreen() {
    // Sample data - replace with actual data from ViewModel
    val billingHistory = remember {
        listOf(
            BillingHistory(
                id = "1",
                invoiceNumber = "INV-2024-001",
                date = "Oct 1, 2024",
                amount = 49.99,
                status = BillingStatus.PAID,
                dueDate = "Oct 15, 2024",
                description = "Premium Fiber - October 2024"
            ),
            BillingHistory(
                id = "2",
                invoiceNumber = "INV-2024-002",
                date = "Nov 1, 2024",
                amount = 49.99,
                status = BillingStatus.PENDING,
                dueDate = "Nov 15, 2024",
                description = "Premium Fiber - November 2024"
            ),
            BillingHistory(
                id = "3",
                invoiceNumber = "INV-2023-012",
                date = "Sep 1, 2024",
                amount = 49.99,
                status = BillingStatus.PAID,
                dueDate = "Sep 15, 2024",
                description = "Premium Fiber - September 2024"
            ),
            BillingHistory(
                id = "4",
                invoiceNumber = "INV-2023-011",
                date = "Aug 1, 2024",
                amount = 49.99,
                status = BillingStatus.PAID,
                dueDate = "Aug 15, 2024",
                description = "Premium Fiber - August 2024"
            ),
            BillingHistory(
                id = "5",
                invoiceNumber = "INV-2023-010",
                date = "Jul 1, 2024",
                amount = 49.99,
                status = BillingStatus.PAID,
                dueDate = "Jul 15, 2024",
                description = "Premium Fiber - July 2024"
            )
        )
    }

    val totalPaid = billingHistory.filter { it.status == BillingStatus.PAID }.sumOf { it.amount }
    val pendingAmount = billingHistory.filter { it.status == BillingStatus.PENDING }.sumOf { it.amount }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }

        // Header
        item {
            Text(
                text = "Billing",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = TextPrimary
            )
        }

        // Billing Summary
        item {
            BillingSummaryCard(
                totalPaid = totalPaid,
                pendingAmount = pendingAmount
            )
        }

        // Next Payment Due
        item {
            val nextDue = billingHistory.firstOrNull { it.status == BillingStatus.PENDING }
            if (nextDue != null) {
                NextPaymentCard(billingHistory = nextDue)
            }
        }

        // Billing History Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Billing History",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = TextPrimary
                )
                TextButton(onClick = { /* View all */ }) {
                    Text("View All")
                }
            }
        }

        // Billing History List
        items(billingHistory) { billing ->
            BillingHistoryItem(billingHistory = billing)
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
fun BillingSummaryCard(totalPaid: Double, pendingAmount: Double) {
    ModernCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = true
    ) {
        Text(
            text = "Account Summary",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            )
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Total Paid
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SuccessGreen.copy(alpha = 0.1f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Paid",
                        tint = SuccessGreen,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Total Paid",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$${"%.2f".format(totalPaid)}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SuccessGreen
                    )
                }
            }

            // Pending Amount
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (pendingAmount > 0) WarningOrange.copy(alpha = 0.1f) else SurfaceGray
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Pending",
                        tint = if (pendingAmount > 0) WarningOrange else TextSecondary,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Pending",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$${"%.2f".format(pendingAmount)}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = if (pendingAmount > 0) WarningOrange else TextPrimary
                    )
                }
            }
        }
    }
}

@Composable
fun NextPaymentCard(billingHistory: BillingHistory) {
    ModernCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = true
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Next Payment Due",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = billingHistory.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Due date",
                        tint = TextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Due ${billingHistory.dueDate}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "$${"%.2f".format(billingHistory.amount)}",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = TextPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PrimaryButton(
            text = "Pay Now",
            onClick = { /* Handle payment */ },
            icon = Icons.Default.Payment
        )
    }
}

@Composable
fun BillingHistoryItem(billingHistory: BillingHistory) {
    ModernCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = false,
        border = true
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Status Icon
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            when (billingHistory.status) {
                                BillingStatus.PAID -> SuccessGreen.copy(alpha = 0.15f)
                                BillingStatus.PENDING -> WarningOrange.copy(alpha = 0.15f)
                                BillingStatus.OVERDUE -> ErrorRed.copy(alpha = 0.15f)
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = when (billingHistory.status) {
                            BillingStatus.PAID -> Icons.Default.CheckCircle
                            BillingStatus.PENDING -> Icons.Default.Schedule
                            BillingStatus.OVERDUE -> Icons.Default.Error
                        },
                        contentDescription = billingHistory.status.name,
                        tint = when (billingHistory.status) {
                            BillingStatus.PAID -> SuccessGreen
                            BillingStatus.PENDING -> WarningOrange
                            BillingStatus.OVERDUE -> ErrorRed
                        },
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = billingHistory.description,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = billingHistory.invoiceNumber,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    Text(
                        text = billingHistory.date,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextTertiary
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "$${"%.2f".format(billingHistory.amount)}",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = when (billingHistory.status) {
                        BillingStatus.PAID -> SuccessGreen.copy(alpha = 0.15f)
                        BillingStatus.PENDING -> WarningOrange.copy(alpha = 0.15f)
                        BillingStatus.OVERDUE -> ErrorRed.copy(alpha = 0.15f)
                    }
                ) {
                    Text(
                        text = billingHistory.status.name,
                        style = MaterialTheme.typography.labelSmall,
                        color = when (billingHistory.status) {
                            BillingStatus.PAID -> SuccessGreen
                            BillingStatus.PENDING -> WarningOrange
                            BillingStatus.OVERDUE -> ErrorRed
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
