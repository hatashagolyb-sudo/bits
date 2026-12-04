package com.example.bits

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun MainScreen() {
    var tab by remember { mutableStateOf(0) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text(text = "Уровень 1") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text(text = "Уровень 2") })
                Tab(selected = tab == 2, onClick = { tab = 2 }, text = { Text(text = "Уровень 3") })
            }
            when (tab) {
                0 -> SingleScreen(level = 1)
                1 -> SingleScreen(level = 2)
                else -> LogicScreen()
            }
        }
    }
}