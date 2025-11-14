package com.example.lab13

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab13.ui.theme.Lab13Theme

@Composable
fun Ejercicio3Animacion(modifier: Modifier = Modifier) {

    var moved by remember { mutableStateOf(false) }


    val boxSize by animateDpAsState(
        targetValue = if (moved) 50.dp else 100.dp,
        animationSpec = tween(600)
    )


    val offsetX by animateDpAsState(
        targetValue = if (moved) 50.dp else 20.dp,
        animationSpec = spring(dampingRatio = 0.4f)
    )

    val offsetY by animateDpAsState(
        targetValue = if (moved) 50.dp else 20.dp,
        animationSpec = spring(dampingRatio = 0.4f)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(onClick = { moved = !moved }) {
            Text("Mover y Cambiar Tamaño")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .offset(offsetX, offsetY)
                .size(boxSize)
                .background(Color.Cyan)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewEjercicio3() {
    Lab13Theme {
        Ejercicio3Animacion()
    }
}
