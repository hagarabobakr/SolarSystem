package com.jetpack.solarsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetpack.solarsystem.ui.theme.Black
import com.jetpack.solarsystem.ui.theme.DeepBlueNavy
import com.jetpack.solarsystem.ui.theme.DeepNavy
import com.jetpack.solarsystem.ui.theme.Lily_Script_One
import com.jetpack.solarsystem.ui.theme.Rubik
import com.jetpack.solarsystem.ui.theme.SolarSystemTheme
import com.jetpack.solarsystem.ui.theme.Transparent
import com.jetpack.solarsystem.ui.theme.White50Alpha
import com.jetpack.solarsystem.ui.theme.White78Alpha
import com.jetpack.solarsystem.ui.theme.White80Alpha
import com.jetpack.solarsystem.ui.theme.White88Alpha

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {

    val dragOffset = remember {
        mutableFloatStateOf(0f)
    }
    val maxDrag = 1200f
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectVerticalDragGestures(
                    onVerticalDrag = { _, dragAmount ->

                        dragOffset.floatValue =
                            (dragOffset.floatValue - dragAmount)
                                .coerceIn(0f, maxDrag)
                    }
                )
            }
            .background(Brush.verticalGradient(listOf(Black, DeepNavy, DeepBlueNavy)))
            .paint(painterResource(R.drawable.stars), contentScale = ContentScale.Crop)
    ) {

        EarthPlanet(
            dragOffset,
            maxDrag
        )

        StartTexts(
            dragOffset,
            maxDrag
        )

        EndTexts(
            dragOffset,
            maxDrag,
            Modifier.align(Alignment.TopCenter)
        )

        SwipeSection(
            dragOffset,
            maxDrag,
            Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun EarthPlanet(
    dragOffset: MutableFloatState,
    maxDrag: Float
) {
    Image(
        painter = painterResource(R.drawable.earth),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                val progress =
                    (dragOffset.floatValue / maxDrag)
                        .coerceIn(0f, 1f)
                val scale = lerp(
                    start = 2f,
                    end = 0.6f,
                    fraction = progress
                )

                val translateY = lerp(
                    start = 500f,
                    end = -700f,
                    fraction = progress
                )

                scaleX = scale
                scaleY = scale
                translationY = translateY
            }
    )
}

@Composable
private fun StartTexts(
    dragOffset: MutableFloatState,
    maxDrag: Float,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 80.dp)
            .graphicsLayer {
                val progress =
                    (dragOffset.floatValue / maxDrag)
                        .coerceIn(0f, 1f)
                val startAlpha = when {
                    progress < 0.5f -> 1f - (progress / 0.5f)
                    else -> 0f
                }
                translationY =
                    lerp(
                        start = 0f,
                        end = -600f,
                        fraction = progress
                    )

                alpha = startAlpha
            }
    ) {

        Text(
            text = "Earth",
            color = White80Alpha,
            fontFamily = Rubik,
            fontWeight = FontWeight.Bold,
            fontSize = 64.sp,
            letterSpacing = 0.25.sp,
        )

        Text(
            text = "A tiny blue world drifting\n through the endless dark.",
            color = White80Alpha,
            fontFamily = Lily_Script_One,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            letterSpacing = 0.25.sp,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun EndTexts(
    dragOffset: MutableFloatState,
    maxDrag: Float,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(top = 140.dp)
            .graphicsLayer {
                val progress =
                    (dragOffset.floatValue / maxDrag)
                        .coerceIn(0f, 1f)
                val endAlpha = when {
                    progress < 0.5f -> 0f
                    else -> (progress - 0.5f) / 0.5f
                }
                translationY =
                    lerp(
                        start = -600f,
                        end = 0f,
                        fraction = progress
                    )
                alpha = endAlpha
            }
    ) {

        Text(
            text = "Our Solar System",
            color = White,
            fontFamily = Rubik,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
        Text(
            text =
                "Earth is only one small part of a much larger\n story.",
            color = White,
            fontFamily = Lily_Script_One,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun SwipeSection(
    dragOffset: MutableFloatState,
    maxDrag: Float,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(bottom = 32.dp)
            .graphicsLayer {
                val progress =
                    (dragOffset.floatValue / maxDrag)
                        .coerceIn(0f, 1f)
                translationY =
                    lerp(
                        start = 0f,
                        end = 300f,
                        fraction = progress
                    )
                alpha =
                    lerp(
                        start = 1f,
                        end = 0f,
                        fraction = progress
                    )
            }
    ) {

        Icon(
            imageVector = Icons.Default.KeyboardArrowUp,
            contentDescription = null,
            tint = White,
        )

        Icon(
            imageVector = Icons.Default.KeyboardArrowUp,
            contentDescription = null,
            tint = White78Alpha
        )

        Icon(
            imageVector = Icons.Default.KeyboardArrowUp,
            contentDescription = null,
            tint = White50Alpha
        )

        Text(
            text = "Swipe up to explore",
            color = White,
            fontFamily = Rubik,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

private fun lerp(
    start: Float,
    end: Float,
    fraction: Float
): Float {
    return start + (end - start) * fraction
}

@Composable
fun PlantCard() {
    //PlanetInfoItem()
}

@Composable
fun PlanetInfoItem(
    icon: ImageVector,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.Top
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = White50Alpha,
            modifier = Modifier.size(24.dp)
        )

        Spacer(Modifier.width(12.dp))

        Column {

            Text(
                text = title,
                color = White50Alpha,
                fontFamily = Rubik,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(2.dp))

            Text(
                text = value,
                color = White80Alpha,
                fontFamily = Rubik,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlantCardPreview() {
    SolarSystemTheme {
        PlantCard()
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    SolarSystemTheme {
        MainScreen()
    }
}