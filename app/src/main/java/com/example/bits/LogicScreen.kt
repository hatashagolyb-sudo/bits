package com.example.bits

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bits.ui.theme.BitA
import com.example.bits.ui.theme.BitB
import com.example.bits.ui.theme.BitResult

// Уровень 3: числа A и B, операция и результат (только чтение)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogicScreen() {
    var a: Int by remember { mutableStateOf(12) }
    var b: Int by remember { mutableStateOf(10) }
    var selected by remember { mutableStateOf(0) }

    val operations = listOf("AND", "OR", "XOR")
    val result = when (selected) {
        0 -> a and b
        1 -> a or b
        else -> a xor b
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Title(name = "A", value = a)
        BitGrid(
            value = a,
            color = BitA,
            onBitClick = { i -> a = a xor (1 shl i) }
        )

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            operations.forEachIndexed { index, name ->
                SegmentedButton(
                    selected = selected == index,
                    onClick = { selected = index },
                    shape = SegmentedButtonDefaults.itemShape(index, operations.size)
                ) {
                    Text(text = name)
                }
            }
        }

        Title(name = "B", value = b)
        BitGrid(
            value = b,
            color = BitB,
            onBitClick = { i -> b = b xor (1 shl i) }
        )

        Title(name = "A ${operations[selected]} B", value = result)
        BitGrid(value = result, color = BitResult, enabled = false)
    }
}

@Composable
fun Title(name: String, value: Int) {
    Text(
        text = "$name = $value  (0x%08X)".format(value),
        style = MaterialTheme.typography.titleMedium
    )
}