package com.example.seatspot.data.model

import com.google.firebase.firestore.PropertyName

data class ComputerStation(
    val computerId: String = "",
    val computerNumber: Int = 0,

    // Location information
    val floorId: String = "first",
    val labId: String = "",

    // Computer information
    val computerType: String = "WINDOWS",
    val operatingSystem: String = "",
    val specifications: String = "",

    // Map Kotlin property "active" to Firestore field "isActive"
    @get:PropertyName("isActive")
    @set:PropertyName("isActive")
    var active: Boolean = true
)