package com.bodnar.lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenContainer(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, style = MaterialTheme.typography.titleMedium) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("←", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            content = content
        )
    }
}

@Composable
fun ButtonsScreen(onBack: () -> Unit) {
    ScreenContainer("Buttons Showcase", onBack) {
        Button(onClick = {}, modifier = Modifier.fillMaxWidth(0.85f), shape = RoundedCornerShape(8.dp)) { Text("Filled Button") }
        ElevatedButton(onClick = {}, modifier = Modifier.fillMaxWidth(0.85f), shape = RoundedCornerShape(8.dp)) { Text("Elevated Button") }
        OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth(0.85f), shape = RoundedCornerShape(8.dp)) { Text("Outlined Button") }
    }
}

@Composable
fun CheckboxesScreen(onBack: () -> Unit) {
    ScreenContainer("Checkboxes Selector", onBack) {
        var checked1 by remember { mutableStateOf(false) }
        var checked2 by remember { mutableStateOf(true) }
        Card(modifier = Modifier.fillMaxWidth(0.85f), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked1, onCheckedChange = { checked1 = it })
                    Text("Enable option A", style = MaterialTheme.typography.bodyMedium)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked2, onCheckedChange = { checked2 = it })
                    Text("Enable option B", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipsScreen(onBack: () -> Unit) {
    ScreenContainer("Chips & Tag Components", onBack) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            var selected1 by remember { mutableStateOf(false) }
            var selected2 by remember { mutableStateOf(true) }

            FilterChip(
                selected = selected1,
                onClick = { selected1 = !selected1 },
                label = { Text("Active Status", style = MaterialTheme.typography.labelLarge) }
            )
            FilterChip(
                selected = selected2,
                onClick = { selected2 = !selected2 },
                label = { Text("High Priority", style = MaterialTheme.typography.labelLarge) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatepickerScreen(onBack: () -> Unit) {
    ScreenContainer("Datepicker Selection", onBack) {
        val datePickerState = rememberDatePickerState()
        var showDialog by remember { mutableStateOf(false) }

        Button(onClick = { showDialog = true }, shape = RoundedCornerShape(8.dp)) { Text("Open Calendar") }

        if (showDialog) {
            DatePickerDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = { Button(onClick = { showDialog = false }) { Text("Apply") } }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}

@Composable
fun DialogScreen(onBack: () -> Unit) {
    ScreenContainer("Modal Dialog Window", onBack) {
        var showDialog by remember { mutableStateOf(false) }
        Button(onClick = { showDialog = true }, shape = RoundedCornerShape(8.dp)) { Text("Trigger System Dialog") }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("System Alert", style = MaterialTheme.typography.titleMedium) },
                text = { Text("The Material 3 responsive UI dialog has been configured properly.", style = MaterialTheme.typography.bodyMedium) },
                confirmButton = { Button(onClick = { showDialog = false }) { Text("Dismiss") } }
            )
        }
    }
}

@Composable
fun DividerScreen(onBack: () -> Unit) {
    ScreenContainer("Horizontal Dividers", onBack) {
        Text("Upper content block segment", style = MaterialTheme.typography.bodyLarge)
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 1.dp)
        Text("Lower content block segment", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun ProgressBarScreen(onBack: () -> Unit) {
    ScreenContainer("Progress & Indicators", onBack) {
        CircularProgressIndicator(strokeWidth = 3.dp)
        Spacer(modifier = Modifier.height(12.dp))
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth(0.85f))
    }
}

@Composable
fun RadioButtonsScreen(onBack: () -> Unit) {
    ScreenContainer("Radio Selection Lists", onBack) {
        val options = listOf("Primary Choice", "Secondary Option", "Alternative Mode")
        var selectedOption by remember { mutableStateOf(options[0]) }

        Card(modifier = Modifier.fillMaxWidth(0.85f), shape = RoundedCornerShape(12.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                options.forEach { text ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        RadioButton(selected = (text == selectedOption), onClick = { selectedOption = text })
                        Text(text, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
fun SwitchScreen(onBack: () -> Unit) {
    ScreenContainer("State Trigger Switches", onBack) {
        var checked by remember { mutableStateOf(false) }
        Card(shape = RoundedCornerShape(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                Switch(checked = checked, onCheckedChange = { checked = it })
                Text(if (checked) "Configuration Active" else "Configuration Disabled", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimepickerScreen(onBack: () -> Unit) {
    ScreenContainer("Timepicker Component", onBack) {
        val timePickerState = rememberTimePickerState()
        var showDialog by remember { mutableStateOf(false) }

        Button(onClick = { showDialog = true }, shape = RoundedCornerShape(8.dp)) { Text("Set System Time") }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = { Button(onClick = { showDialog = false }) { Text("Save") } },
                text = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        TimePicker(state = timePickerState)
                    }
                }
            )
        }
    }
}