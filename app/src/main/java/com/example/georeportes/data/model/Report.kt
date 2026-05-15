package com.example.georeportes.data.model

data class Report(
    val id: String,
    val title: String,
    val description: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val imageUri: String? = null
)
