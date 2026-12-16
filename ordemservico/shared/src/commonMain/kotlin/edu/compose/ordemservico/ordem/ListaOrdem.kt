package edu.compose.ordemservico.ordem

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.compose.ordemservico.Dados

@Composable
fun ListaOrdens(visualizar: (Int) -> Unit) {
    LazyColumn(Modifier.padding(20.dp)) {
        items(Dados.ordens) {
            CardOrdem(it, visualizar)
        }
    }
}