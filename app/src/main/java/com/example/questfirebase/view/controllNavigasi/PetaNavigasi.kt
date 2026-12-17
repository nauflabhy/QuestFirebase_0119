package com.example.questfirebase.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.questfirebase.repositori.AplikasiDataSiswa
import com.example.questfirebase.view.DetailSiswaScreen
import com.example.questfirebase.view.EntrySiswaScreen
import com.example.questfirebase.view.HomeScreen
import com.example.questfirebase.view.route.DestinasiDetail
import com.example.questfirebase.view.route.DestinasiEntry
import com.example.questfirebase.view.route.DestinasiHome

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val container = (context.applicationContext as AplikasiDataSiswa).container

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { id ->
                    navController.navigate("${DestinasiDetail.route}/$id")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(
                navigateBack = {
                    navController.navigate(DestinasiHome.route)
                }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.LongType })
        ) { backStackEntry ->
            val siswaId = backStackEntry.arguments?.getLong(DestinasiDetail.itemIdArg) ?: 0L
            DetailSiswaScreen(
                siswaId = siswaId,
                navigateBack = { navController.navigateUp() },
                repositorySiswa = container.repositorySiswa
            )
        }
    }
}
