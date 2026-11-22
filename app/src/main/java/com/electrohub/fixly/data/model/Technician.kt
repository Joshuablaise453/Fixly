package com.electrohub.fixly.data.model

data class Technician(
    val id: String,
    val name: String,
    val phone: String,
    val role: String = "Certified Technician",
    val assignedJobCount: Int = 0,
    val isAvailable: Boolean = true
)
