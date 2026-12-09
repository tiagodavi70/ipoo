package edu.compose.aula10.ordem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.getSelectedDate
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format.DateTimeFormatBuilder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntradaOrdem() {
    val listaTipos = listOf("Informática", "Manutenção", "Compras")

    var codigo by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var data = rememberDatePickerState()
    var mostrarData by remember { mutableStateOf(false) }

    Column(Modifier.padding(50.dp)) {
        TextField(codigo,
            onValueChange = {
                codigo = it
            },
            label = { Text("Código") }
        )
        listaTipos.forEach {
            Row(Modifier, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(tipo == it, onClick = {
                    tipo = it
                })
                Text(it)
            }
        }

        Button(onClick = {mostrarData = true}) {
            Text(
                if (data.getSelectedDate() == null)
                    "Entra com a data"
                else
                    data.getSelectedDate().toString()
            )
        }
        if (mostrarData) {
            DatePickerDialog(onDismissRequest = {mostrarData = false},
                confirmButton = {
                    Button(onClick = {mostrarData = false}) {Text("Salvar data")}
                }) {
                DatePicker(data)
            }
        }

        Button(onClick = {
            val ordemServico = OrdemServico(codigo, tipo)
            codigo = ""
            tipo = ""
            Ordem.salvarOrdens(ordemServico)
        }) { Text("Salvar") }

        Text(data.getSelectedDate().toString())

        Text(LocalDate(2026,6,29).toString())
    }
}