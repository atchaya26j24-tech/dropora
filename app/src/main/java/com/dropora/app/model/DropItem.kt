package com.dropora.app.model

enum class DropType(val label: String) {
    NOTE("Note"),
    LINK("Link"),
    FILE("File")
}

data class DropItem(
    val id: Long,
    val title: String,
    val content: String,
    val type: DropType,
    val timestamp: String
)
