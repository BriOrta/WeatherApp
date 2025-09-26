package com.aeternam.weatherapp.presentation.recomposition

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import kotlin.random.Random

@Composable
internal fun ColorScreen(navController: NavController){
    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

                Column(modifier = Modifier.fillMaxWidth().weight(.5f).background(Color.Red)) {
                    Text("Some text")
                }
                Column(modifier = Modifier.fillMaxWidth().weight(.5f).background(Color.Blue)) {
                    Row {
                        Text("Recomposition Screen2")
                    }
                }
        }
    }
}

@Composable
internal fun RecompositionScreen(navController: NavController){
    var counter by remember { mutableIntStateOf(0) }
    var counter2 = 0
    var color by remember { mutableStateOf(Color.Red) }

    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize().background(Color.LightGray)) {
            Column{
                Text("Some text")
                Text("Counter: $counter")
                Button(onClick = {counter++}) {
                    Icon(imageVector = Icons.Default.AddCircle, contentDescription = "A Circle")
                    Text("Increment")
                }
                ChildComposable(counter2) { counter2++ }
                Button(onClick = {  }) {
                    Icon(imageVector = Icons.Default.AddCircle, contentDescription = "A Circle")
                    Text("Change color")
                }
            }
        }
    }
}

@Composable
fun ChildComposable(counter2:Int,incrementCounter: () -> Unit){
    var counter by remember { mutableIntStateOf(0) }


    Text("Counter: $counter")
    Button(onClick = {counter++}) {
        Icon(imageVector = Icons.Default.AddCircle, contentDescription = "A Circle")
        Text("Out of scope remembered counter")
    }

    Text("Counter2: $counter2")
    Button(onClick = {incrementCounter()}) {
        Icon(imageVector = Icons.Default.AddCircle, contentDescription = "A Circle")
        Text("Increment2")
    }
}