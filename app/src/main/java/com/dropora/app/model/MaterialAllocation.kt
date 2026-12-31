package com.dropora.app.model

enum class AllocationStatus(val label: String) {
    DISPATCHED("Dispatched"),
    DELIVERED("Delivered")
}

data class MaterialAllocation(
    val id: Long,
    val resourceName: String,
    val quantity: Int,
    val unit: String,
    val assignedTo: String,
    val destination: String,
    val status: AllocationStatus = AllocationStatus.DISPATCHED
)
