package com.montes.tagudin

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun PlaceScreen(onFullScreenChange: (Boolean) -> Unit) {
    var selectedPlace by remember { mutableStateOf<Place?>(null) }

    // Notify parent about full-screen
    LaunchedEffect(selectedPlace) {
        onFullScreenChange(selectedPlace != null)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // List view
        if (selectedPlace == null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(PlaceData.places) { place ->
                    PlaceCard(place = place) { selectedPlace = place }
                }
            }
        }

        // Detail view
        selectedPlace?.let { place ->
            PlaceDetailScreen(place = place) {
                selectedPlace = null
            }
        }
    }
}
