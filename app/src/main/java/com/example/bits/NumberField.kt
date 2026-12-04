package com.example.bits

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Поле ввода десятичного числа
@Composable
fun NumberField(label: String, value: Int, onValueChange: (Int) -> Unit) {
    OutlinedTextField(
        value = value.toString(),
        onValueChange = { input: String ->
            val number = if (input.isEmpty()) 0 else input.toIntOrNull()
            if (number != null) onValueChange(number)
        },
        label = { Text(text = label) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}