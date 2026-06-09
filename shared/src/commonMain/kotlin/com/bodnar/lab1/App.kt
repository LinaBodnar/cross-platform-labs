package com.bodnar.lab1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.jetbrains.compose.resources.painterResource
import kotlinx.coroutines.delay

import lab1.shared.generated.resources.Res
import lab1.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    val timeZoneHelper = remember { TimeZoneHelperImpl() }
    var currentTimeText by remember { mutableStateOf("") }
    var showContent by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        try {
            Napier.base(DebugAntilog())
        } catch (e: Exception) {}
    }

    LaunchedEffect(showContent) {
        if (showContent) {
            while (true) {
                currentTimeText = "${timeZoneHelper.currentTime()} (${timeZoneHelper.currentTimeZone()})"
                delay(1000L)
            }
        }
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = {
                showContent = !showContent

                val staticTime = "${timeZoneHelper.currentTime()} (${timeZoneHelper.currentTimeZone()})"
                Napier.d("LAB2_LOG: Кнопку натиснуто! Поточний статус: $showContent, час кліку: $staticTime")
            }) {
                Text("Click me!")
            }

            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    
                    Text("Compose: $greeting")

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Поточний час: $currentTimeText",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}