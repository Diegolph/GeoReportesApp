package com.example.georeportes.data.api

import com.example.georeportes.data.model.Report
import com.example.georeportes.data.model.ReportRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("reports")
    suspend fun getReports(): Response<List<Report>>

    @POST("reports")
    suspend fun createReport(
        @Body reportRequest: ReportRequest
    ): Response<Report>
}
