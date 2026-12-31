package com.dropora.app.model

enum class UserRole(val label: String, val description: String) {
    ADMIN("Admin", "Manage drops, volunteers, and workspace settings"),
    VOLUNTEER("Volunteer", "View, add, and update assigned drops")
}
