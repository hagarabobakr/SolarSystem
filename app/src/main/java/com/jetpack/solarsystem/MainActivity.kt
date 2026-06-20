package com.jetpack.solarsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.jetpack.solarsystem.ui.theme.Black
import com.jetpack.solarsystem.ui.theme.DarkGrayText
import com.jetpack.solarsystem.ui.theme.DarkOverlay80
import com.jetpack.solarsystem.ui.theme.DeepBlueNavy
import com.jetpack.solarsystem.ui.theme.DeepNavy
import com.jetpack.solarsystem.ui.theme.SolarSystemTheme
import com.jetpack.solarsystem.ui.theme.White16Alpha
import com.jetpack.solarsystem.ui.theme.White50Alpha
import com.jetpack.solarsystem.ui.theme.White66Alpha
import com.jetpack.solarsystem.ui.theme.White78Alpha
import com.jetpack.solarsystem.ui.theme.White80Alpha
import com.jetpack.solarsystem.ui.theme.White88Alpha

val Rubik = FontFamily(
    Font(R.font.rubik_regular, weight = FontWeight.Normal),
    Font(R.font.rubik_medium, weight = FontWeight.Medium),
    Font(R.font.rubik_bold, weight = FontWeight.Bold),
    Font(R.font.rubik_extrabold, weight = FontWeight.ExtraBold),
    Font(R.font.rubik_black, weight = FontWeight.Black),
    Font(R.font.rubik_semibold, weight = FontWeight.SemiBold),
    Font(R.font.rubik_light, weight = FontWeight.Light),
)

val Lily_Script_One = FontFamily(
    Font(R.font.lilyscriptone_regular, weight = FontWeight.Normal),
)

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
            .background(
                Brush.verticalGradient(
                    listOf(
                        Black,
                        DeepNavy,
                        DeepBlueNavy
                    )
                )
            )
            .paint(
                painterResource(R.drawable.stars),
                contentScale = ContentScale.Crop
            )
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
fun PlanetCardsStack(
    dragOffset: MutableFloatState,
    maxDrag: Float,
    modifier: Modifier = Modifier
) {
    var cardsOffset by remember {
        mutableFloatStateOf(0f)
    }

    val progress =
        (dragOffset.floatValue / maxDrag)
            .coerceIn(0f, 1f)

    val cardsProgress =
        ((progress - 0.6f) / 0.4f)
            .coerceIn(0f, 1f)

    Box(
        modifier = modifier
            .graphicsLayer {

                alpha = cardsProgress

                translationY =
                    lerp(
                        500f,
                        0f,
                        cardsProgress
                    )
            }
            .pointerInput(Unit) {

                detectVerticalDragGestures(
                    onVerticalDrag = { _, dragAmount ->

                        cardsOffset =
                            (cardsOffset - dragAmount)
                                .coerceAtLeast(0f)
                    }
                )
            }
    )
    {
        val cardHeight = 800f
        planets.forEachIndexed { index, planet ->

            PlanetCard(
                planet = planet,
                modifier = Modifier
                    .graphicsLayer {

                        translationY =
                            (index * cardHeight)
                    }
                    .zIndex(
                        (100 - index).toFloat()
                    )
            )
        }
    }
}

@Composable
fun PlanetCard(
    planet: PlanetUiState,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 40.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 0.5.dp,
                    color = DarkGrayText,
                    shape = RoundedCornerShape(20.dp)
                )
                .background(
                    color = DarkOverlay80,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 14.dp,
                    bottom = 20.dp
                )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                Spacer(modifier = Modifier.width(130.dp))
                Column(modifier = Modifier.padding(bottom = 24.dp)) {
                    Text(
                        text = planet.name,
                        color = White88Alpha,
                        fontFamily = Rubik,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = 0.25.sp,
                    )

                    Text(
                        text = planet.subtitle,
                        color = White66Alpha,
                        fontFamily = Rubik,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        letterSpacing = 0.25.sp,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                PlanetInfoItem(
                    modifier = Modifier.weight(1f),
                    icon = painterResource(R.drawable.weight_scale),
                    title = "You Would Weigh",
                    value = planet.weight
                )

                VerticalDivider(
                    thickness = 0.5.dp,
                    color = White16Alpha,
                    modifier = Modifier
                        .height(30.dp)
                        .padding(end = 16.dp)
                )

                PlanetInfoItem(
                    modifier = Modifier.weight(1f),
                    icon = painterResource(R.drawable.sun),
                    title = "One Day",
                    value = planet.dayLength
                )
            }

            HorizontalDivider(
                thickness = 0.5.dp,
                color = White16Alpha,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                PlanetInfoItem(
                    modifier = Modifier.weight(1f),
                    icon = painterResource(R.drawable.temperature),
                    title = "Temperature",
                    value = planet.temperature
                )

                VerticalDivider(
                    thickness = 0.5.dp,
                    color = White16Alpha,
                    modifier = Modifier
                        .height(30.dp)
                        .padding(end = 16.dp)
                )

                PlanetInfoItem(
                    modifier = Modifier.weight(1f),
                    icon = painterResource(R.drawable.alert_circle),
                    title = "Additional Info",
                    value = planet.additionalInfo
                )
            }
        }

        Image(
            painter = painterResource(id = planet.image),
            contentDescription = planet.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .scale(2f)
                .offset(
                    x = (20).dp,
                    y = (-25).dp
                )
                .zIndex(1f)
        )
    }
}

@Composable
fun PlanetInfoItem(
    icon: Painter,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Icon(
            painter = icon,
            contentDescription = null,
            tint = White66Alpha,
            modifier = Modifier.size(20.dp)
        )

        Column {

            Text(
                text = title,
                color = White66Alpha,
                fontFamily = Rubik,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                letterSpacing = 0.25.sp,
            )

            Text(
                text = value,
                color = White88Alpha,
                fontFamily = Rubik,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                letterSpacing = 0.25.sp,
            )
        }
    }
}

data class PlanetUiState(
    val id: Int,
    val image: Int,
    val name: String,
    val subtitle: String,
    val weight: String,
    val dayLength: String,
    val temperature: String,
    val additionalInfo: String
)

val planets = listOf(
    PlanetUiState(
        id = 1,
        image = R.drawable.mars,
        name = "Mars",
        subtitle = "The next colony",
        weight = "70kg → 27kg",
        dayLength = "24.6 Hours",
        temperature = "-65°C",
        additionalInfo = "Red Dust Storms"
    ),
    PlanetUiState(
        id = 2,
        image = R.drawable.mercury,
        name = "Mercury",
        subtitle = "The Fastest Planet",
        weight = "70kg → 26kg",
        dayLength = "1,408 Hours",
        temperature = "167°C ",
        additionalInfo = "Birthday every\n 88 days"
    ),
    PlanetUiState(
        id = 3,
        image = R.drawable.venus,
        name = "The Toxic Beauty",
        subtitle = "Red Planet",
        weight = "70kg → 63kg",
        dayLength = "243 Days",
        temperature = "465°C",
        additionalInfo = "Sun rises from West"
    ),
    PlanetUiState(
        id = 4,
        image = R.drawable.jupiter,
        name = "Jupiter",
        subtitle = "The Heavy Giant",
        weight = "70kg → 177kg",
        dayLength = "9.9 Hours",
        temperature = "-110°C,",
        additionalInfo = "Has 95 Moons"
    ),
    PlanetUiState(
        id = 5,
        image = R.drawable.uranus,
        name = "Uranus",
        subtitle = "The Lazy Iceberg",
        weight = "70kg → 62kg",
        dayLength = "17 Hours",
        temperature = "-224°C,",
        additionalInfo = "diamond Shower"
    ),
    PlanetUiState(
        id = 6,
        image = R.drawable.neptune,
        name = "Neptune",
        subtitle = "The Windy World",
        weight = "70kg → 79kg",
        dayLength = "24.6 Hours",
        temperature = "-214°C",
        additionalInfo = "Wind faster than Sound"
    )
)

@Preview()
@Composable
fun PlantCardPreview() {
    SolarSystemTheme {
        PlanetCard(
            planet = PlanetUiState(
                id = 1,
                image = R.drawable.venus,
                name = "Venus",
                subtitle = "Morning Star",
                weight = "70kg → 63kg",
                dayLength = "5832 Hours",
                temperature = "464°C",
                additionalInfo = "Hottest planet"
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    SolarSystemTheme {
        MainScreen()
    }
}