package com.example.georeportes.ui.screens

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.georeportes.data.model.Report

@Composable
fun ReportDetailScreen(
    report: Report?,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Detalle del reporte",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (report == null) {
            Text(text = "No se encontró el reporte.")
        } else {
            Text(
                text = report.title,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Descripción: ${report.description}")
            Text(text = "Latitud: ${report.latitude ?: "Sin dato"}")
            Text(text = "Longitud: ${report.longitude ?: "Sin dato"}")

            Spacer(modifier = Modifier.height(16.dp))

            if (report.imageUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(Uri.parse(report.imageUri)),
                    contentDescription = "Imagen del reporte",
                    modifier = Modifier
                        .size(220.dp)
                        .padding(8.dp),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text(text = "Imagen: Sin imagen")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }
}
