@file:OptIn(ExperimentalMaterial3Api::class)

package com.bodnar.lab1

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import com.bodnar.lab1.ui.screens.MainScreen
import com.bodnar.lab1.ui.theme.AppTheme

@Composable
fun App() {
    AppTheme {
        MainScreen()
    }
}