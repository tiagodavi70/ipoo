package edu.compose.aula10

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Abas() {
    var abaAtiva by remember { mutableStateOf(0) }
    var cores by remember { mutableStateOf(mutableListOf(Color.Black, Color.Black, Color.Black)) }
    cores[abaAtiva] = Color.Blue
    fun selecionar() {
        cores.fill(Color.Black)
        cores[abaAtiva] = Color.Blue
    }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        // Header
        Row(Modifier
            .weight(.2f)
            .background(Color.White)
            .padding(20.dp)) {
            ElevatedButton({
                abaAtiva = 0
                selecionar()
            }, colors = ButtonDefaults.buttonColors().copy(
                containerColor = cores[0]
            )) { Text("Aba 1") }
            Spacer(Modifier.width(5.dp))
            ElevatedButton({
                abaAtiva = 1
                selecionar()
            }, colors = ButtonDefaults.buttonColors().copy(
                containerColor = cores[1]
            )) { Text("Aba 2") }
            Spacer(Modifier.width(5.dp))
            ElevatedButton({
                abaAtiva = 2
                selecionar()
            }, colors = ButtonDefaults.buttonColors().copy(
                containerColor = cores[2]
            )) { Text("Aba 3") }
        }
        // Body
        Column(Modifier.weight(.8f)) {
            when (abaAtiva) {
                0 -> {
                    Text("Corpo 1")
                }
                1 -> {
                    Text("Corpo 2")
                }
                2 -> {
                    Text("Corpo 3")
                }
            }
        }
    }

}