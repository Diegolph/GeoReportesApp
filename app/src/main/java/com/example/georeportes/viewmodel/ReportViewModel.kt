package com.example.georeportes.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.georeportes.data.model.Report
import com.example.georeportes.data.model.ReportRequest
import com.example.georeportes.data.repository.ReportRepository
import kotlinx.coroutines.launch

class ReportViewModel : ViewModel() {

    private val repository = ReportRepository()

    var reports = mutableStateListOf<Report>()
        private set

    init {
        loadReports()
    }

    fun loadReports() {
        viewModelScope.launch {
            val result = repository.getReports()
            reports.clear()
            reports.addAll(result)
        }
    }

    fun addReport(
        title: String,
        description: String,
        latitude: Double? = null,
        longitude: Double? = null,
        imageUri: String? = null
    ) {
        viewModelScope.launch {
            val request = ReportRequest(
                title = title,
                description = description,
                latitude = latitude,
                longitude = longitude,
                imageUri = imageUri
            )

            val createdReport = repository.createReport(request)

            if (createdReport != null) {
                reports.add(createdReport)
            }
        }
    }

    fun getReportById(id: String): Report? {
        return reports.find { it.id == id }
    }
}
