package edu.compose.aula10

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import aula10.shared.generated.resources.Res
import aula10.shared.generated.resources.add_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24
import aula10.shared.generated.resources.arrow_back_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24
import edu.compose.aula10.ordem.CardOrdemServico
import edu.compose.aula10.ordem.EntradaOrdem
import edu.compose.aula10.ordem.Ordem
import edu.compose.aula10.ordem.OrdemServico
import edu.compose.aula10.ordem.listaServicos
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.painterResource

@Composable
fun Aplicacao() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(
            navController,
            "listaOrdens"
        ) {
            composable("listaOrdens") {
                ListaOrdens({ codigo ->
                    navController.navigate("mostrarOrdem/${codigo}")
                }, {
                    navController.navigate("entradaOrdem")
                })
            }
            composable("entradaOrdem") {
                Column {
                    EntradaOrdem()
                    Button({
                        navController.popBackStack()
                    }) {
                        Icon(painterResource(Res.drawable.arrow_back_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24), "voltar")
                        Spacer(Modifier.width(10.dp))
                        Text("Voltar")
                    }
                }
            }
            composable("mostrarOrdem/{codigo}") { entry ->
                val codigo = entry.savedStateHandle.get<String>("codigo")
                val ordem = Ordem.ordens.filter {it.codigo == codigo}[0]

                Column {
                    //Text("$codigo")
                    MostrarOrdem(ordem)
                    Button({
                        navController.popBackStack()
                    }) {
                        Icon(painterResource(Res.drawable.arrow_back_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24), "voltar")
                        Spacer(Modifier.width(10.dp))
                        Text("Voltar")
                    }
                }
            }
        }
    }
}

@Composable
fun ListaOrdens(visualizarOrdem: (String) -> Unit, criarOrdem: () -> Unit) {
    var ordens by remember { mutableStateOf(Ordem.ordens) }
    MaterialTheme {
        Column {
            LazyColumn(modifier = Modifier
                .padding(10.dp)
                .weight(.9f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(ordens) {
                    CardOrdemServico(it, visualizarOrdem)
                    Spacer(Modifier.size(10.dp))
                }
            }
            Button(criarOrdem, Modifier
                .padding(10.dp)
                .weight(.1f)) {
                Icon(painterResource(Res.drawable.add_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24), "adicionar")
                Spacer(Modifier.width(10.dp))
                Text("Criar nova ordem")
            }
        }
    }
}

@Composable
fun MostrarOrdem(ordem: OrdemServico) {
    Column {
        Text("${ordem.codigo}")
        Spacer(Modifier.size(10.dp))
        Text("${ordem.tipo}")
        Spacer(Modifier.size(20.dp))
    }
}