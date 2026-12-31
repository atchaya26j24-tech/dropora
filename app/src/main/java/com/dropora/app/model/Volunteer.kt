package com.dropora.app.model

data class Volunteer(
    val id: Long,
    val name: String,
    val phone: String,
    val zone: String,
    val available: Boolean = true
)
