package com.bodnar.lab1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bodnar.lab1.ui.theme.AppTheme
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource

import lab1.shared.generated.resources.Res
import lab1.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    LaunchedEffect(Unit) {
        try {
            Napier.base(DebugAntilog())
        } catch (e: Exception) {}
    }

    AppTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "main") {
                    composable("main") {
                        MainScreen(
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    composable("buttons") { ButtonsScreen(onBack = { navController.popBackStack() }) }
                    composable("checkboxes") { CheckboxesScreen(onBack = { navController.popBackStack() }) }
                    composable("chips") { ChipsScreen(onBack = { navController.popBackStack() }) }
                    composable("datepicker") { DatepickerScreen(onBack = { navController.popBackStack() }) }
                    composable("dialog") { DialogScreen(onBack = { navController.popBackStack() }) }
                    composable("divider") { DividerScreen(onBack = { navController.popBackStack() }) }
                    composable("progress") { ProgressBarScreen(onBack = { navController.popBackStack() }) }
                    composable("radio") { RadioButtonsScreen(onBack = { navController.popBackStack() }) }
                    composable("switch") { SwitchScreen(onBack = { navController.popBackStack() }) }
                    composable("timepicker") { TimepickerScreen(onBack = { navController.popBackStack() }) }
                }
            }
        }
    }
}

@Composable
fun MainScreen(onNavigate: (String) -> Unit) {
    val timeZoneHelper = remember { TimeZoneHelperImpl() }
    var currentTimeText by remember { mutableStateOf("") }
    var showContent by remember { mutableStateOf(false) }

    LaunchedEffect(showContent) {
        if (showContent) {
            while (true) {
                currentTimeText = "${timeZoneHelper.currentTime()} (${timeZoneHelper.currentTimeZone()})"
                delay(1000L)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { showContent = !showContent },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (showContent) "Hide System Time" else "Show System Time",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                AnimatedVisibility(showContent) {
                    val greeting = remember { Greeting().greet() }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.compose_multiplatform),
                            contentDescription = null,
                            modifier = Modifier.size(45.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Platform: $greeting",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = currentTimeText,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "System Components",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.align(Alignment.Start)
        )

        val menuItems = listOf(
            "Standard Buttons" to "buttons",
            "Checkboxes" to "checkboxes",
            "Chips & Tags" to "chips",
            "Datepicker Dialog" to "datepicker",
            "Modal Dialog" to "dialog",
            "Horizontal Divider" to "divider",
            "Progress Indicators" to "progress",
            "Radio Buttons" to "radio",
            "State Switches" to "switch",
            "Timepicker Dialog" to "timepicker"
        )

        menuItems.forEach { (title, route) ->
            FilledTonalButton(
                onClick = { onNavigate(route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = "→",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}