package com.example.georeportes.data.model

data class ReportRequest(
    val title: String,
    val description: String,
    val latitude: Double?,
    val longitude: Double?,
    val imageUri: String?
)
