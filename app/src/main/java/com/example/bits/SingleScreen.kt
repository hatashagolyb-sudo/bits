package com.example.bits

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bits.ui.theme.BitA
import kotlin.random.Random

// Уровни 1 и 2: всё состояние экрана - одна переменная value
@Composable
fun SingleScreen(level: Int) {
    var value: Int by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ValueCard(value = value)

        BitGrid(
            value = value,
            color = BitA,
            onBitClick = { i -> value = value xor (1 shl i) }
        )

        // Уровень 2: поле ввода и сдвиги
        if (level == 2) {
            NumberField(label = "Число", value = value, onValueChange = { value = it })

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { value = value shl 1 }, modifier = Modifier.weight(1f)) {
                    Text(text = "<<")
                }
                Button(onClick = { value = value shr 1 }, modifier = Modifier.weight(1f)) {
                    Text(text = ">>")
                }
                Button(onClick = { value = value ushr 1 }, modifier = Modifier.weight(1f)) {
                    Text(text = ">>>")
                }
            }
        }

        // Уровень 1: Сброс, Случайное число, NOT
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { value = 0 },
                contentPadding = PaddingValues(4.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Сброс")
            }
            Button(
                onClick = { value = Random.nextInt() },
                contentPadding = PaddingValues(4.dp),
                modifier = Modifier.weight(2f)
            ) {
                Text(text = "Случайное число")
            }
            Button(
                onClick = { value = value.inv() },
                contentPadding = PaddingValues(4.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "NOT")
            }
        }
    }
}