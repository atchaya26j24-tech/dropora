package com.dropora.app.model

enum class RequestStatus(val label: String) {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed")
}

data class ReliefRequest(
    val id: Long,
    val requesterName: String,
    val phone: String,
    val location: String,
    val category: String,
    val urgency: String,
    val details: String,
    val status: RequestStatus = RequestStatus.PENDING
)
