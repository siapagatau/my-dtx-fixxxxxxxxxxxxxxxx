package com.kendang.realpads

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Dialog "Pengaturan": 1 slider horizontal per pad (P1..P12) buat preset yang lagi
// aktif, jadi tiap pad bisa disetel tingkatan volumenya sendiri-sendiri (misalnya
// sample pad tertentu kerekam lebih keras/lembek dari yang lain). Berubah langsung
// kedengeran efeknya (onVolumeChange dipanggil live tiap geser, gak nunggu tombol
// konfirmasi) - konsisten sama slider volume kendang/musik yang udah ada.
@Composable
fun PadVolumeDialog(
    preset: Int,
    padVolumes: Map<Int, Float>,
    onVolumeChange: (pad: Int, volume: Float) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = PanelColor,
        title = { Text("Volume Pad - P$preset", color = PadTextColor, fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .width(280.dp)
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                (1..PresetStorage.MAX_PAD).forEach { pad ->
                    val volume = padVolumes[pad] ?: 1f
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "PAD $pad",
                            color = TextDim,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            modifier = Modifier.width(56.dp)
                        )
                        Slider(
                            value = volume,
                            onValueChange = { onVolumeChange(pad, it) },
                            valueRange = 0f..1.5f,
                            colors = SliderDefaults.colors(
                                thumbColor = ThemeState.accentColor,
                                activeTrackColor = ThemeState.accentColor,
                                inactiveTrackColor = CtrlPanelColor
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            "${(volume * 100).toInt()}%",
                            color = TextDim,
                            fontSize = 11.sp,
                            modifier = Modifier.width(40.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ThemeState.accentColor,
                    contentColor = ThemeState.accentTextColor
                )
            ) {
                Text("TUTUP", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            }
        }
    )
}
