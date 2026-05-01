package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    ThermostatScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ThermostatScreen(modifier: Modifier = Modifier) {

    var temperatura by remember { mutableIntStateOf(20) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Termostato Inteligente",
            style = MaterialTheme.typography.headlineMedium
        )

        TemperaturaDisplay(temperatura = temperatura)

        Spacer(modifier = Modifier.height(32.dp))

        TemperaturaControls(
            onIncrease = { temperatura++ },
            onDecrease = { temperatura-- }
        )
    }
}

@Composable
fun TemperaturaDisplay (temperatura: Int) {

    val isHot = temperatura >= 25
    val color = if (isHot) Color.Red else Color.Blue
    val icon = if (isHot) Icons.Default.WbSunny else Icons.Default.AcUnit

    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Estado temperatura",
            tint = color,
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text (
            text = "$temperatura °C",
            style = MaterialTheme.typography.displayLarge,
            color = color
        )

    }


}

@Composable
fun TemperaturaControls(
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
){
    Row (
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = onDecrease) {
            Text("Bajar")
        }
        Button(onClick = onIncrease){
            Text("Subir")
        }
    }
}
