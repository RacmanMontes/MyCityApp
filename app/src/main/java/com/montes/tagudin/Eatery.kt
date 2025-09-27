package com.montes.tagudin

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color

data class Eatery(
    @StringRes val name: Int,
    @StringRes val description: Int,
    @DrawableRes val imageRes: Int,
    val cardColor: Color
)
