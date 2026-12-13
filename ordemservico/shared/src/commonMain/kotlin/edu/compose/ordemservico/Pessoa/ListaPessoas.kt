package edu.compose.ordemservico.Pessoa

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.unit.dp
import edu.compose.ordemservico.Dados

@Composable
fun ListaPessoas() {
    LazyColumn(Modifier.padding(5.dp)) {
        items(Dados.pessoas) {
            CardPessoa(it)
            Spacer(Modifier.height(10.dp))
        }
    }
}