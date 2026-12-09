package edu.compose.aula10.ordem

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import aula10.shared.generated.resources.Res
import aula10.shared.generated.resources.visibility_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24
import kotlinx.serialization.*
import org.jetbrains.compose.resources.painterResource

@Serializable
data class OrdemServico(val codigo: String, val tipo: String)

fun listaServicos(): List<OrdemServico> {
    return listOf(
        OrdemServico("12312", "Informática"),
        OrdemServico("45234", "Manuntenção"),
        OrdemServico("34234", "Compras")
    )
}

@Composable
fun CardOrdemServico(ordem: OrdemServico, visualizarOrdem: (String) -> Unit) {
    Card {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(ordem.codigo)
            Spacer(Modifier.size(20.dp))
            Text(ordem.tipo)
            Spacer(Modifier.width(100.dp))
            Button({
                visualizarOrdem(ordem.codigo)
            }) {
                Icon(painterResource(Res.drawable.visibility_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24),
                    "visualizar")
                Spacer(Modifier.width(5.dp))
                Text("Visualizar")
            }
        }
    }
}