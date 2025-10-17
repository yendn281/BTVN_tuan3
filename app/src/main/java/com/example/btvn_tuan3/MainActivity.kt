package com.example.btvn_tuan3

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.btvn_tuan3.screens.*

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "components_list") {
        composable("components_list") { ComponentsListScreen(navController) }
        composable("text_detail") { TextDetailScreen() }
        composable("image_detail") { ImageDetailScreen() }
        composable("textfield_detail") { TextFieldDetailScreen() }
        composable("row_layout") { RowLayoutScreen() }
    }
}
