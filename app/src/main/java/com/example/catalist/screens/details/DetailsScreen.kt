package com.example.catalist.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.error
import com.example.catalist.R
import com.example.catalist.screens.theme.CatalistTheme

@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    state: DetailsState,
    onWikipediaClick: (String) -> Unit
) {

    if (state.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        ElevatedCard(
            modifier = Modifier.padding(16.dp),
        ) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .crossfade(true)
                        .data(state.imageUrl)
                        .error(R.mipmap.ic_launcher_round)
                        .build(),
                    contentDescription = "Cat Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(state.imageRatio)
                        .clip(RoundedCornerShape(6.dp))
                        .padding(bottom = 16.dp),
                    contentScale = ContentScale.Crop,
                )
                Text(
                    text = state.name,
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = state.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = "Origin: ${state.origin}",
                    modifier = Modifier.padding(bottom = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )

                HorizontalDivider()
                Text(
                    text = "Temperament: ${state.temperament.joinToString(", ")}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Lifespan: ${state.lifespan}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Weight: ${state.weight}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                HorizontalDivider()


                state.behavior.forEach { (key, value) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(
                            text = "$key:",
                            style = MaterialTheme.typography.bodyMedium,
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        repeat(5) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        color = if (it >= value) Color.LightGray else Color(0xFF5EA8C8),
                                        shape = CircleShape
                                    )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                    }
                }
                HorizontalDivider()

                Text(
                    text = if (state.isRare) "This is a rare breed." else "This is not a rare breed.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Button(
                    onClick = { onWikipediaClick(state.wikiUrl) },
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    colors = ButtonDefaults.buttonColors().copy(
                        containerColor = Color(0xFFB3DDEF),
                        contentColor = Color.Black
                    )
                ) {
                    Text(text = "Learn More on Wikipedia")
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewDetailsScreen() {
    CatalistTheme {
        DetailsScreen(
            state = DetailsState(
                isLoading = false,
                name = "Persian Cat",
                description = "The Persian cat is a long-haired breed of cat characterized by its round face and short muzzle.",
                imageUrl = "", // Ostaviti prazno za placeholder
                imageRatio = 1.5f,
                origin = "Iran",
                temperament = listOf("Calm", "Affectionate", "Quiet"),
                lifespan = "12 – 17 years",
                weight = "3 – 5 kg",
                behavior = mapOf(
                    "Playfulness" to 3,
                    "Friendliness" to 5,
                    "Activity" to 2,
                    "Trainability" to 4
                ),
                isRare = true,
                wikiUrl = "https://en.wikipedia.org/wiki/Persian_cat"
            ),
            onWikipediaClick = {}
        )
    }
}
