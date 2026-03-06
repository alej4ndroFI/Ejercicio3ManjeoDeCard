package com.mexiti.listacomida.data

import com.mexiti.listacomida.R
import com.mexiti.listacomida.model.Platillo

class DataSource {
    fun LoadPlatillos(): List<Platillo> {
        return listOf(
            Platillo(R.drawable.desayuno, R.string.desayuno_nombre, R.string.desayuno_precio, R.string.oferta_30),
            Platillo(R.drawable.hamburger, R.string.hamburger_nombre, R.string.hamburger_precio, R.string.oferta_30),
            Platillo(R.drawable.pizza, R.string.pizza_nombre, R.string.pizza_precio, R.string.oferta_30),
            Platillo(R.drawable.postre, R.string.postre_nombre, R.string.postre_precio, R.string.oferta_30)
        )
    }
}