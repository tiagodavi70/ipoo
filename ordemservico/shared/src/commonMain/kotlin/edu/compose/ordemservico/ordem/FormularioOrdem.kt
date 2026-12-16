package edu.compose.ordemservico.ordem

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import edu.compose.ordemservico.Dados
import kotlinx.datetime.toKotlinLocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioOrdem(voltar: () -> Unit) {

    val id by remember { mutableStateOf(Dados.ordens.size + 1) }
    var categoria by remember { mutableStateOf("")}
    var estado by remember { mutableStateOf("Iniciada") }
    var dataInicio = rememberDatePickerState()
    var nifResponsavel by remember { mutableStateOf("") }
    var nomeResponsavel by remember { mutableStateOf("") }

    val listaCategorias = listOf<String>("Manutenção", "Compras")
    val listaEstados = listOf<String>("Iniciada", "Finalizada")

    var mostrarData by remember { mutableStateOf(false) }
    var mostrarResponsavel by remember { mutableStateOf(false)}
    Column(Modifier.padding(20.dp)) {
        TextField(id.toString(), onValueChange = {}, label = { Text("Id")})

        Spacer(Modifier.height(20.dp))
        Text("Categoria: ")
        listaCategorias.forEach {
            Row(Modifier, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(categoria == it, onClick = {
                    categoria = it
                })
                Text(it)
            }
        }
        Spacer(Modifier.height(20.dp))
        Text("Estado: ")
        listaEstados.forEach {
            Row(Modifier, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(estado == it, onClick = {
                    estado = it
                })
                Text(it)
            }
        }
        Spacer(Modifier.height(20.dp))

        Button({mostrarData = true}) {
            Text(
                if (dataInicio.getSelectedDate() == null)
                    "Clica para entrar com a data"
                else
                    dataInicio.getSelectedDate().toString()
            )
        }
        if (mostrarData) {
            DatePickerDialog(onDismissRequest = {mostrarData = false},
                confirmButton = {
                    Button({mostrarData = false}) { Text("Salvar Data")}
                }) {
                DatePicker(dataInicio)
            }
        }
        Spacer(Modifier.height(20.dp))

        Button({mostrarResponsavel = !mostrarResponsavel}) {
            Text(
                if (nifResponsavel == "")
                    "Selecione um responsavel"
                else
                    nomeResponsavel
            )
        }
        DropdownMenu(expanded = mostrarResponsavel,
            onDismissRequest = {mostrarResponsavel = false}) {
            Dados.pessoas.forEach {
                DropdownMenuItem({Text("${it.nome}")}, {
                    nifResponsavel = it.nif
                    nomeResponsavel = it.nome
                    mostrarResponsavel = false
                })
            }
        }
        Button({
            val responsavel = Dados.pessoas.filter { it.nif == nifResponsavel }[0]
            val data = dataInicio.getSelectedDate()!!.toKotlinLocalDate()
            val ordemServico = OrdemServico(id,categoria,estado,data, responsavel)
            Dados.salvarOrdem(ordemServico)
            voltar()
        }) { Text("Salvar e voltar") }
    }
}