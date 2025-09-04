package com.example.newsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NewsScreen() {
    val latest = listOf(
        "El presidente de EE.UU. no muestra signos de arrepentimiento…",
        "Bañarse en la piscina del desierto de Cleopatra…",
        "Gigantes tecnológicos anuncian…"
    )
    val around = listOf(
        "El presidente de EE.UU. no muestra signos de arrepentimiento…",
        "Bañarse en la piscina del desierto de Cleopatra",
        "Gigantes tecnológicos",
        "El rover de Marte envía…",
        "Descubren artefacto antiguo…",
        "Nuevas imágenes del telescopio…"
    )

    Scaffold(

        //Top search bar
        topBar = {

            Box(
                Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    placeholder = { Text("Buscar") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    singleLine = true,
                    enabled = false, // solo visual
                    shape = RoundedCornerShape(50.dp)
                )
            }
        }
        ///asdasd


    ) { inner ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(inner)
                .background(Color(0xFFF6F6F6))
                .padding(horizontal = 16.dp)
        ) {
            // Tab row
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text("Noticias", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Eventos", color = Color(0xFFB0B0B0), fontSize = 20.sp)
                Text("Clima", color = Color(0xFFB0B0B0), fontSize = 20.sp)
            }

            Spacer(Modifier.height(16.dp))










            // Title for under searchbar
            Text("Últimas noticias", fontWeight = FontWeight.Bold, fontSize = 22.sp)

            Spacer(Modifier.height(12.dp))













            // Lazyrow area for news carrousoul
            LazyRow(
                contentPadding = PaddingValues(horizontal = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(latest) { title ->
                    Box(
                        modifier = Modifier
                            .width(260.dp)
                            .height(140.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF6C63FF)), // morado de ejemplo
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                text = title,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                lineHeight = 20.sp
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = "febrero 08 - 2024",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))















            // Alrededor del mundo Title
            Text("Alrededor del mundo", fontWeight = FontWeight.Bold, fontSize = 22.sp)

            Spacer(Modifier.height(12.dp))

            // Grid with the last 4 boxes
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(around) { title ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                    ) {
                        // Placeholder de imagen (reservado)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                                .background(Color(0xFFE7E7E7))
                        )

                        // Texto
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFE0E0E0))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = title,
                                fontSize = 14.sp,
                                lineHeight = 18.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewNewsScreen() {
    MaterialTheme { NewsScreen() }
}
