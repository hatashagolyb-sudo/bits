package com.example.bits

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bits.ui.theme.BitOff
import com.example.bits.ui.theme.BitText

// 32 бита: 4 ряда по 8, старший бит слева сверху
@Composable
fun BitGrid(
    value: Int,
    color: Color,
    enabled: Boolean = true,
    onBitClick: (Int) -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        for (row in 0..3) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                for (col in 0..7) {
                    val i = 31 - (row * 8 + col)
                    val bit = (value shr i) and 1

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (bit == 1) color else BitOff)
                            .clickable(enabled = enabled, onClick = { onBitClick(i) })
                    ) {
                        Text(
                            text = bit.toString(),
                            color = BitText,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
        }
    }
}