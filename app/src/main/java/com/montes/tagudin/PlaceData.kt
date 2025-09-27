package com.montes.tagudin

import androidx.compose.ui.graphics.Color
import com.montes.tagudin.R

object PlaceData {
    val places = listOf(
        Place(
            name = R.string.place_tagudin_municipal,
            description = R.string.place_tagudin_desc,
            imageRes = R.drawable.tagudin_municipal,
            cardColor = Color(0xFF3E3844) // added color
        ),
        Place(
            name = R.string.place_church,
            description = R.string.place_church_desc,
            imageRes = R.drawable.church,
            cardColor = Color(0xFF3E3844) // added color
        ),
        Place(
            name = R.string.place_beach,
            description = R.string.place_beach_desc,
            imageRes = R.drawable.beach,
            cardColor = Color(0xFF3E3844) // added color
        ),

        Place(
            name = R.string.place_ispsc,
            description = R.string.place_school_desc,
            imageRes = R.drawable.ispsc,
            cardColor = Color(0xFF3E3844) // added color
    ),
        Place(
            name = R.string.place_market,
            description = R.string.place_market_desc,
            imageRes = R.drawable.market,
            cardColor = Color(0xFF3E3844) // added color
    )
    )
}