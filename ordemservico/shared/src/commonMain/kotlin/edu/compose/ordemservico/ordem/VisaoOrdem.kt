package edu.compose.ordemservico.ordem

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.compose.ordemservico.Dados

@Composable
fun CardOrdem(ordem: OrdemServico, visualizar: (Int) -> Unit) {
    Card {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("${ordem.id}")
            Spacer(Modifier.width(30.dp))
            Text("${ordem.dataInicio}")
            Spacer(Modifier.width(30.dp))
            Text("${ordem.estado}")
            Spacer(Modifier.width(50.dp))
            Button({
                visualizar(ordem.id)
            }) { Text("Ver Ordem Completa")}
        }
    }
}

@Composable
fun CompletoOrdem(ordem: OrdemServico) {
    val listaEstados = listOf<String>("Iniciada", "Finalizada")
    var estado by remember { mutableStateOf("${ordem.estado}") }

    Column(Modifier.padding(20.dp)) {
        Text("${ordem.id}")
        Spacer(Modifier.width(30.dp))
        Text("${ordem.dataInicio}")
        Spacer(Modifier.width(30.dp))
        Text("${ordem.categoria}")
        Spacer(Modifier.width(50.dp))
        Text("${ordem.responsavel.nome}")
        Spacer(Modifier.width(20.dp))
        Text("Estado: ")
        listaEstados.forEach {
            Row(Modifier, verticalAlignment = Alignment.CenterVertically) {
                RadioButton(estado == it, onClick = {
                    estado = it
                    ordem.estado = it
                    Dados.salvarTudo()
                })
                Text(it)
            }
        }
        Spacer(Modifier.height(50.dp))
    }
}