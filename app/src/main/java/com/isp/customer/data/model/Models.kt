package com.isp.customer.data.model

data class Customer(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val avatarUrl: String? = null
)

data class InternetPackage(
    val id: String,
    val name: String,
    val speed: Int, // in Mbps
    val price: Double,
    val dataLimit: String, // e.g., "Unlimited", "500 GB"
    val validUntil: String
)

data class SpeedData(
    val timestamp: Long,
    val downloadSpeed: Float, // in Mbps
    val uploadSpeed: Float // in Mbps
)

data class BillingHistory(
    val id: String,
    val invoiceNumber: String,
    val date: String,
    val amount: Double,
    val status: BillingStatus,
    val dueDate: String,
    val description: String
)

enum class BillingStatus {
    PAID,
    PENDING,
    OVERDUE
}

data class Ticket(
    val id: String,
    val subject: String,
    val description: String,
    val status: TicketStatus,
    val createdAt: String,
    val priority: TicketPriority
)

enum class TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}

enum class TicketPriority {
    LOW,
    MEDIUM,
    HIGH,
    URGENT
}

data class RouterSettings(
    val ssid: String,
    val password: String,
    val connectedDevices: Int,
    val ipAddress: String,
    val macAddress: String,
    val firmwareVersion: String
)
