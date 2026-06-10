package com.bodnar.lab1

import androidx.compose.runtime.*
import androidx.compose.ui.input.key.*
import androidx.compose.ui.window.*

fun main() = application {
    var windowCount by remember { mutableStateOf(1) }

    repeat(windowCount) { index ->
        Window(
            onCloseRequest = {
                if (windowCount == 1) exitApplication()
                else windowCount--
            },
            title = "Lab1 — Вікно ${index + 1}",
        ) {
            MenuBar {
                Menu("Файл") {
                    Item(
                        "Нове вікно",
                        shortcut = KeyShortcut(Key.N, ctrl = true)
                    ) {
                        windowCount++
                    }
                    Separator()
                    Item(
                        "Закрити",
                        shortcut = KeyShortcut(Key.W, ctrl = true)
                    ) {
                        if (windowCount == 1) exitApplication()
                        else windowCount--
                    }
                    Item(
                        "Вийти",
                        shortcut = KeyShortcut(Key.Q, ctrl = true)
                    ) {
                        exitApplication()
                    }
                }
                Menu("Вікно") {
                    Item("Нове вікно", shortcut = KeyShortcut(Key.N, ctrl = true, shift = true)) {
                        windowCount++
                    }
                }
            }
            App()
        }
    }
}