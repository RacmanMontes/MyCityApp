package com.montes.tagudin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Sample eateries list
val sampleEateries = listOf(
    Eatery(R.string.pakbet, R.string.eatery_pakbet_desc, R.drawable.pakbet, Color(0xFF3E3844)),
    Eatery(R.string.longanisa, R.string.eatery_longanisa_desc, R.drawable.longanisa, Color(0xFF3E3844)),
    Eatery(R.string.empanada, R.string.eatery_empanada_desc, R.drawable.empanada, Color(0xFF3E3844)),
    Eatery(R.string.dinaraan, R.string.eatery_dinaraan_desc, R.drawable.dinaraan, Color(0xFF3E3844)),
    Eatery(R.string.sanglaw, R.string.eatery_sanglaw_desc, R.drawable.sanglaw, Color(0xFF3E3844))

)

@Composable
fun EateryScreen(onEaterySelected: (Eatery) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 16.dp), // apply padding directly
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp) // horizontal padding for all items
    ) {
        items(sampleEateries) { eatery ->
            EateryCard(eatery) { onEaterySelected(eatery) }
        }
    }
}

