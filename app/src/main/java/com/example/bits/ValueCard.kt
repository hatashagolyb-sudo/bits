package com.example.bits

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ValueCard(value: Int) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "DEC: $value", style = MaterialTheme.typography.displaySmall)
            Text(text = "HEX: 0x%08X".format(value), style = MaterialTheme.typography.titleMedium)
            Text(text = "BIN: " + toBinary(value), style = MaterialTheme.typography.bodySmall)
        }
    }
}

// 00000000 00000000 00000000 00001101
fun toBinary(value: Int): String {
    return Integer.toBinaryString(value).padStart(32, '0').chunked(8).joinToString(" ")
}