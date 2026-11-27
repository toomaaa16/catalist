
package com.example.catalist.screens.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.catalist.screens.theme.CatalistTheme

@Composable
fun CatListItem(
    modifier: Modifier = Modifier,
    state: CatListItemState,
    ) {
    Column(
        modifier = modifier,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = state.race,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(color = Color(0xFFDBDCDB), shape = RoundedCornerShape(5.dp))
                    .padding(horizontal = 3.dp, vertical = 2.dp)
            )
            Text(
                text = state.alternativeRaces,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.DarkGray,
                maxLines = 2,
            )
        }
        Text(
            text = state.description,
            overflow = TextOverflow.Ellipsis,
            maxLines = 3,
            style = MaterialTheme.typography.bodyMedium
        )


        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            items(state.temperaments) { attribute ->
                ChipItem(
                    modifier = Modifier,
                    text = attribute
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

    }
}

@Composable
fun ChipItem(
    modifier: Modifier = Modifier,
    text: String,
    backgroundColor: Color = Color(0xFFB3DDEF), // plava
    textColor: Color = Color.Black
) {
    val width = LocalConfiguration.current.screenWidthDp.dp / 5

    Box(
        modifier = modifier
            .shadow(
                elevation = 4.dp, // blaga senka
                shape = CircleShape,
                clip = false
            )
            .clip(CircleShape)
            .background(color = backgroundColor)
            .widthIn(max = width)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview
@Composable
fun PreviewCatListItem(modifier: Modifier = Modifier) {
    CatalistTheme {
        CatListItem(
            state = CatListItemState(
                race = "persijska",
                alternativeRaces = "britanska , evropska",
                description = "Macka sa dugim repom ima kandze i dasdsadsadasdasdasdsadsadsadsadsadsadsadsadsadsa" +
                        "dasdsadsadsadasdsadasdsadsa" +
                        "lepe oci",
                temperaments = listOf("playful", "angry", "friendly")
            )
        )
    }
}
