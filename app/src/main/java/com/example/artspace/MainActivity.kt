package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceLayout(
                        modifier = Modifier
                            .padding(innerPadding)
                            .background(Color.Black)
                    )
                }
            }
        }
    }
}

@Composable
fun ArtSpaceLayout(modifier: Modifier = Modifier) {
    var artState by remember { mutableStateOf(0) }
    val displayState = artState + 1
    val imageResource = when(artState) {
        0 -> R.drawable.bailey_1_edited
        1 -> R.drawable.baily_portrait_edited
        2 -> R.drawable.bailey_hug_edited
        else -> -1
    }
    val contentDescResource = when(artState) {
        0 -> R.string.bailey_suspicious_content_desc
        1 -> R.string.bailey_portrait_content_desc
        2 -> R.string.bailey_hug_content_desc
        else -> -1
    }
    val titleResource = when(artState) {
        0 -> R.string.title_suspicious_bailey
        1 -> R.string.title_portrait_bailey
        2 -> R.string.title_loving_embrace_bailey
        else -> -1
    }
    val artistResource = when(artState) {
        0 -> R.string.artist_bernard_2026
        1 -> R.string.artist_bernard_2025
        2 -> R.string.artist_bernard_2025
        else -> -1
    }
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Surface(
            border = BorderStroke(8.dp, Color.DarkGray),
            modifier = Modifier
                .shadow(8.dp)
                .requiredHeightIn(150.dp, 500.dp)
        ) {
            Image(
                painterResource(imageResource),
                contentDescription = stringResource(contentDescResource)
            )
        }
        Column {
            Surface(
                modifier = Modifier
                    .padding(4.dp)
                    .size(32.dp, 24.dp),
                shape = RoundedCornerShape(8.dp),
                color = Color.LightGray
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$displayState/3")
                }
            }
            Box(modifier = Modifier.background(Color.DarkGray)) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        stringResource(titleResource),
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color.White
                    )
                    Text(
                        stringResource(artistResource),
                        color = Color.White
                    )
                }
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Button(
                    onClick = {
                       artState = when(artState) {
                           0 -> 2
                           1 -> 0
                           2 -> 1
                           else -> 0
                       }
                    },
                    modifier = Modifier.size(144.dp, 40.dp)
                ) {
                    Text(stringResource(R.string.button_previous))
                }
                Button(
                    onClick = {
                        artState = when(artState) {
                            0 -> 1
                            1 -> 2
                            2 -> 0
                            else -> 0
                        }
                    },
                    modifier = Modifier.size(144.dp, 40.dp)
                ) {
                    Text(stringResource(R.string.button_next))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceLayoutPreview() {
    ArtSpaceTheme {
        ArtSpaceLayout(modifier = Modifier.background(Color.Black))
    }
}
