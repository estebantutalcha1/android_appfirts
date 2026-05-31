package com.example.ejemplo1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            text = stringResource(R.string.welcome_message)
        )

        Spacer(modifier = Modifier.height(24.dp))

        CategoryButton(
            text = stringResource(R.string.cat_aseo),
            onClick = { navController.navigate("aseo") }
        )

        CategoryButton(
            text = stringResource(R.string.cat_papas),
            onClick = { navController.navigate("papas") }
        )

        CategoryButton(
            text = stringResource(R.string.cat_gaseosas),
            onClick = { navController.navigate("gaseosas") }
        )

        CategoryButton(
            text = stringResource(R.string.cat_zenu),
            onClick = { navController.navigate("zenu") }
        )
    }
}

@Composable
fun CategoryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(text)
    }
}