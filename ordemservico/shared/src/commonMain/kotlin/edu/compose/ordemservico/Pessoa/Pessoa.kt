package edu.compose.ordemservico.Pessoa

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.Serializable

@Serializable
data class Pessoa(val nome: String, val nif: String) {
    init {
        require(nif.length == 9)
    }
}

@Composable
fun CardPessoa(pessoa: Pessoa) {
    Card {
        Row(Modifier.padding(20.dp)) {
            Text("${pessoa.nome}")
            Spacer(Modifier.width(20.dp))
            Text("${pessoa.nif}")
        }
    }
}