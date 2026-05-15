package com.example.georeportes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.georeportes.ui.screens.CreateReportScreen
import com.example.georeportes.ui.screens.LoginScreen
import com.example.georeportes.ui.screens.RegisterScreen
import com.example.georeportes.ui.screens.ReportDetailScreen
import com.example.georeportes.ui.screens.ReportListScreen
import com.example.georeportes.viewmodel.ReportViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val reportViewModel: ReportViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onLoginClick = {
                    navController.navigate("report_list")
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterClick = {
                    navController.navigate("report_list") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("report_list") {
            ReportListScreen(
                reports = reportViewModel.reports,
                onCreateReportClick = {
                    navController.navigate("create_report")
                },
                onReportClick = { reportId ->
                    navController.navigate("report_detail/$reportId")
                }
            )
        }

        composable("create_report") {
            CreateReportScreen(
                onSaveClick = { title, description, latitude, longitude, imageUri ->
                    reportViewModel.addReport(
                        title = title,
                        description = description,
                        latitude = latitude,
                        longitude = longitude,
                        imageUri = imageUri
                    )
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "report_detail/{reportId}",
            arguments = listOf(
                navArgument("reportId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val reportId = backStackEntry.arguments?.getString("reportId") ?: ""
            val report = reportViewModel.getReportById(reportId)

            ReportDetailScreen(
                report = report,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
