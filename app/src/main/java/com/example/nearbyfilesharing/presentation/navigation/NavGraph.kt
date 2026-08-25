package com.example.nearbyfilesharing.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Settings

@Serializable
data class Details(val itemId: String)

