package com.dropora.app.model

data class ReliefResource(
    val id: Long,
    val name: String,
    val category: String,
    val quantity: Int,
    val unit: String,
    val location: String
)
