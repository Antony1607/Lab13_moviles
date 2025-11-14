package com.example.lab13

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.togetherWith
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class EstadoPantalla {
    CARGANDO,
    CONTENIDO,
    ERROR
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimacionContenido() {

    var estado by remember { mutableStateOf(EstadoPantalla.CARGANDO) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        AnimatedContent(
            targetState = estado,
            transitionSpec = {
                fadeIn(animationSpec = tween(700)) togetherWith
                        fadeOut(animationSpec = tween(700))
            },
            label = ""
        ) { target ->

            when (target) {
                EstadoPantalla.CARGANDO -> Text(" Cargando...")
                EstadoPantalla.CONTENIDO -> Text(" Contenido cargado exitosamente")
                EstadoPantalla.ERROR -> Text(" Ocurrió un error")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = {
            estado = when (estado) {
                EstadoPantalla.CARGANDO -> EstadoPantalla.CONTENIDO
                EstadoPantalla.CONTENIDO -> EstadoPantalla.ERROR
                EstadoPantalla.ERROR -> EstadoPantalla.CARGANDO
            }
        }) {
            Text("Cambiar estado")
        }
    }
}

