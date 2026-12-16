package com.horus.hyperclock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

private val Lavender = Color(0xFFD8B5FF)
private val DeepViolet = Color(0xFF25104E)
private val NightBlue = Color(0xFF142A59)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HyperClockScreen() }
    }
}

@Composable
private fun HyperClockScreen() {
    var scale by remember { mutableFloatStateOf(1f) }
    var colorChoice by remember { mutableIntStateOf(0) }
    val clockColor = if (colorChoice == 0) Lavender else Color(0xFFE6E2FF)

    MaterialTheme(colorScheme = darkColorScheme()) {
        Column(
            Modifier.fillMaxSize().background(Color(0xFF0D1118))
                .verticalScroll(rememberScrollState()).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("HYPERCLOCK", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black)
            Text("Lock-screen concept · v0.1 preview", color = Color(0xFF9BA7B8), fontSize = 13.sp)

            LockPreview(scale = scale, clockColor = clockColor)

            Text("Размер часов", color = Color.White, fontWeight = FontWeight.SemiBold)
            Slider(value = scale, onValueChange = { scale = it }, valueRange = 0.78f..1.12f)
            Text("Цвет цифр", color = Color.White, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(selected = colorChoice == 0, onClick = { colorChoice = 0 }, label = { Text("Лаванда") })
                FilterChip(selected = colorChoice == 1, onClick = { colorChoice = 1 }, label = { Text("Холодный белый") })
            }
            Text(
                "Пока это визуальный предпросмотр. Системные часы HiOS ещё не изменяются.",
                color = Color(0xFFFFD18B), fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun LockPreview(scale: Float, clockColor: Color) {
    val today = LocalDate.now()
    val month = today.monthValue
    val day = today.dayOfMonth
    val weekday = today.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH).uppercase()

    Box(
        Modifier.fillMaxWidth().height(590.dp)
            .background(
                Brush.linearGradient(listOf(Color(0xFF6D318E), DeepViolet, NightBlue, Color(0xFF101A3C))),
                RoundedCornerShape(28.dp)
            )
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val spots = listOf(
                Triple(Offset(size.width * .18f, size.height * .18f), 150f, Color(0x887B2CC7)),
                Triple(Offset(size.width * .80f, size.height * .32f), 180f, Color(0x665A69D9)),
                Triple(Offset(size.width * .38f, size.height * .72f), 210f, Color(0x887D28B7)),
                Triple(Offset(size.width * .86f, size.height * .84f), 130f, Color(0x665D3FCB))
            )
            spots.forEach { (center, radius, color) ->
                drawCircle(Brush.radialGradient(listOf(color, Color.Transparent), center, radius), radius, center)
            }
        }

        Column(
            Modifier.align(Alignment.TopEnd).padding(top = 54.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(day.toString().padStart(2, '0'), color = clockColor, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("/", color = clockColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(month.toString().padStart(2, '0'), color = clockColor, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Box(Modifier.background(clockColor, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 13.dp)) {
                Text(weekday, color = DeepViolet, fontSize = 15.sp, fontWeight = FontWeight.Black)
            }
        }

        Column(
            Modifier.fillMaxWidth().align(Alignment.Center).padding(horizontal = 34.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text("23", color = clockColor, fontSize = (204 * scale).sp, lineHeight = (174 * scale).sp,
                fontWeight = FontWeight.Black, letterSpacing = (-13).sp, maxLines = 1)
            Text("50", color = clockColor, fontSize = (204 * scale).sp, lineHeight = (174 * scale).sp,
                fontWeight = FontWeight.Black, letterSpacing = (-13).sp, maxLines = 1)
        }

        BotanicalForeground(Modifier.align(Alignment.Center).fillMaxWidth().height(285.dp))

        Row(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("◉", color = clockColor, fontSize = 23.sp)
            Text("Swipe up to unlock", color = Color(0xFFD9D3E7), fontSize = 11.sp)
            Text("▣", color = clockColor, fontSize = 23.sp)
        }
    }
}

@Composable
private fun BotanicalForeground(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val cx = size.width * .48f
        val baseY = size.height * .78f
        val stem = Path().apply {
            moveTo(cx, baseY)
            cubicTo(cx - 16f, baseY - 85f, cx + 24f, baseY - 150f, cx + 4f, baseY - 235f)
        }
        drawPath(stem, Color(0xFF26134E), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 9f))
        val petals = listOf(
            Offset(-26f, -194f), Offset(23f, -209f), Offset(-42f, -155f),
            Offset(42f, -161f), Offset(-55f, -112f), Offset(52f, -116f),
            Offset(-30f, -68f), Offset(30f, -73f)
        )
        petals.forEachIndexed { index, p ->
            drawOval(
                color = if (index % 2 == 0) Color(0xFFB88AEF) else Color(0xFF6F39A8),
                topLeft = Offset(cx + p.x - 19f, baseY + p.y - 30f),
                size = androidx.compose.ui.geometry.Size(38f, 64f),
                alpha = .96f
            )
            drawOval(
                color = Color(0xFF251044),
                topLeft = Offset(cx + p.x - 11f, baseY + p.y - 21f),
                size = androidx.compose.ui.geometry.Size(22f, 46f),
                alpha = .65f
            )
        }
        drawCircle(Color(0xFFE4C8FF), 9f, Offset(cx + 4f, baseY - 225f))
    }
}
