package com.bodnar.lab1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bodnar.lab1.TimeZoneHelper
import com.bodnar.lab1.TimeZoneHelperImpl
import com.bodnar.lab1.ui.components.TimeRangePicker
import com.bodnar.lab1.ui.dialogs.MeetingResultDialog

@Composable
fun MeetingTimeScreen(
    modifier: Modifier = Modifier,
    selectedZones: List<String>
) {
    val helper: TimeZoneHelper = remember { TimeZoneHelperImpl() }
    var startHour by remember { mutableStateOf(9) }
    var endHour by remember { mutableStateOf(18) }
    var showResult by remember { mutableStateOf(false) }
    var meetingResults by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Час зустрічі",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        // Картка з вибраними зонами
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    "Зони для пошуку",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                if (selectedZones.isEmpty()) {
                    Text(
                        "Спочатку додайте зони на вкладці \"Часові зони\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    selectedZones.forEach { zone ->
                        Text(
                            zone,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        Text(
            "Оберіть інтервал",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        TimeRangePicker(
            label = "Початок",
            hour = startHour,
            onHourChange = { newHour -> startHour = newHour }
        )

        TimeRangePicker(
            label = "Кінець",
            hour = endHour,
            onHourChange = { newHour -> endHour = newHour }
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                val goodHours = helper.search(startHour, endHour, selectedZones)
                meetingResults = if (goodHours.isEmpty()) {
                    emptyList()
                } else {
                    goodHours.map { hour ->
                        val h = hour.toString().padStart(2, '0')
                        buildString {
                            append("$h:00  ")
                            selectedZones.forEach { zoneId ->
                                val name = zoneId.split("/").last()
                                append("$name: ${helper.getTime(zoneId)}  ")
                            }
                        }
                    }
                }
                showResult = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            enabled = selectedZones.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Text(
                "Знайти",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }

    if (showResult) {
        MeetingResultDialog(
            results = meetingResults,
            onDismiss = { showResult = false }
        )
    }
}