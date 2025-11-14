package com.example.lab13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab13.ui.theme.Lab13Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab13Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Ejercicio2Color(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Ejercicio2Color(modifier: Modifier = Modifier) {

    // Estado para cambiar entre azul y verde
    var isGreen by remember { mutableStateOf(false) }

    // Animación del color
    val animatedColor by animateColorAsState(
        targetValue = if (isGreen) Color.Green else Color.Blue,
        animationSpec = tween(durationMillis = 800)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Botón para cambiar el color
        Button(onClick = { isGreen = !isGreen }) {
            Text("Cambiar color")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Cuadro que cambia de color animado
        Box(
            modifier = Modifier
                .size(160.dp)
                .background(animatedColor)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewEjercicio2() {
    Lab13Theme {
        Ejercicio2Color()
    }
}
