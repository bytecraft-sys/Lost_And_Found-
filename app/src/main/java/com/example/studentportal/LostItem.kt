package com.example.studentportal

data class LostItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val date: String = "",
    val location: String = "",
    val claimed: Boolean = false,
    val claimedBy: String? = null
)