package com.montes.tagudin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HomeScreen(onCategoryClick: (String) -> Unit = {}) {
    LazyColumn( // ✅ now scrollable
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

                verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp) // space at bottom
    ) {
        // Hero Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(333.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.tagudin_municipal),
                    contentDescription = "Beautiful view of Tagudin",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Gradient Overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color(0xAA1A73E8)
                                ),
                                startY = 300f,
                                endY = 800f
                            )
                        )
                )

                // Welcome Text
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(5.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Welcome to",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "TAGUDIN",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Ilocos Sur, Philippines",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.9f),


                    )
                }
            }
        }
        // Category Label
        item {
            Text(
                text = "Category...",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 0.8.dp),
                        fontSize = 20.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold

            )
        }

        // Category Cards
        item {
            CategoryCard(
                title = "Places",
                subtitle = "Discover beautiful locations",
                imageRes = R.drawable.beach,
                cardColor = Color(0xFF3E3844),
                onClick = { onCategoryClick("places") }
            )
        }

        item {
            CategoryCard(
                title = "Foods",
                subtitle = "Taste local cuisine",
                imageRes = R.drawable.ic_food,
                cardColor = Color(0xFF3E3844),
                onClick = { onCategoryClick("eatery") }
            )
        }
    }
}



@Composable
fun CategoryCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    cardColor: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = cardColor,
        modifier = Modifier
            .fillMaxWidth()
            .height(113.dp) // ✅ balanced fixed height
            .padding(horizontal = 8.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(5.dp),
                ambientColor = cardColor.copy(alpha = 0.3f),
                spotColor = cardColor.copy(alpha = 0.5f)
            )
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            // Image Section
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp))
            )

            // Text Section
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }


            }
        }
    }
}
