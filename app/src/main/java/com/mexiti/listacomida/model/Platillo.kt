package com.mexiti.listacomida.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Platillo(
    @DrawableRes val drawableResourceId: Int,
    @StringRes val nameResourceId: Int,
    @StringRes val priceResourceId: Int,
    @StringRes val offerResourceId: Int
)