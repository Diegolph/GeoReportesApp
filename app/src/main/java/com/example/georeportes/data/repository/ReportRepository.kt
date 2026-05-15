package com.example.georeportes.data.repository

import android.util.Log
import com.example.georeportes.data.api.RetrofitClient
import com.example.georeportes.data.model.Report
import com.example.georeportes.data.model.ReportRequest

class ReportRepository {

    private val api = RetrofitClient.apiService

    suspend fun getReports(): List<Report> {
        return try {
            val response = api.getReports()

            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                Log.e("API_ERROR", "GET error: ${response.code()} - ${response.errorBody()?.string()}")
                emptyList()
            }
        } catch (e: Exception) {
            Log.e("API_ERROR", "GET exception: ${e.message}", e)
            emptyList()
        }
    }

    suspend fun createReport(reportRequest: ReportRequest): Report? {
        return try {
            val response = api.createReport(reportRequest)

            if (response.isSuccessful) {
                Log.d("API_SUCCESS", "Reporte creado correctamente")
                response.body()
            } else {
                Log.e("API_ERROR", "POST error: ${response.code()} - ${response.errorBody()?.string()}")
                null
            }
        } catch (e: Exception) {
            Log.e("API_ERROR", "POST exception: ${e.message}", e)
            null
        }
    }
}
