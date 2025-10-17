package com.example.btvn_tuan3.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ComponentsListScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("UI Components List", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("text_detail") }, modifier = Modifier.fillMaxWidth()) {
            Text("Text")
        }
        Button(onClick = { navController.navigate("image_detail") }, modifier = Modifier.fillMaxWidth()) {
            Text("Image")
        }
        Button(onClick = { navController.navigate("textfield_detail") }, modifier = Modifier.fillMaxWidth()) {
            Text("TextField")
        }
        Button(onClick = { navController.navigate("row_layout") }, modifier = Modifier.fillMaxWidth()) {
            Text("Row Layout")
        }

    }
}
