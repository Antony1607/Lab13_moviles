import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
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
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorChangerExample()
        }
    }
}

@Composable
fun ColorChangerExample() {

    var isGreen by remember { mutableStateOf(false) }

    val animatedColor by animateColorAsState(
        targetValue = if (isGreen) Color.Green else Color.Blue,
        animationSpec = tween(durationMillis = 800) // Puedes cambiarlo a spring()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Box(
            modifier = Modifier
                .size(200.dp)
                .background(animatedColor)
        )

        Spacer(modifier = Modifier.height(32.dp))


        Button(onClick = { isGreen = !isGreen }) {
            Text("Cambiar color")
        }
    }
}
