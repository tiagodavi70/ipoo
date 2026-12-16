package edu.compose.ordemservico

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.compose.ordemservico.Pessoa.CardPessoa
import edu.compose.ordemservico.Pessoa.FormularioPessoa
import edu.compose.ordemservico.Pessoa.ListaPessoas
import edu.compose.ordemservico.Pessoa.Pessoa
import edu.compose.ordemservico.ordem.CompletoOrdem
import edu.compose.ordemservico.ordem.FormularioOrdem
import edu.compose.ordemservico.ordem.ListaOrdens
import edu.compose.ordemservico.ordem.OrdemServico

@Composable
fun App() {
    //CardPessoa(Pessoa("Tiago", "123123123"))
    // FormularioPessoa()
    //ListaPessoas()

    val navController = rememberNavController()
    NavHost(
        navController,
        "principal"
    ) {
        composable("principal") {
            Column(Modifier.padding(20.dp)) {
                Button({ navController.navigate("pessoas") }) { Text("Pessoas") }
                Spacer(Modifier.height(50.dp))
                Button({navController.navigate(("ordens"))}) { Text("Ordens de serviço") }
            }
        }
        composable("pessoas") {
            Column(Modifier.padding(20.dp)) {
                ListaPessoas()
                Spacer(Modifier.height(50.dp))
                Button({ navController.navigate("novaPessoa") }){Text("Cadastrar nova pessoa")}
                Spacer(Modifier.height(20.dp))
                Button({ navController.popBackStack() }){Text("Voltar")}
            }
        }
        composable("novaPessoa") {
            FormularioPessoa({navController.popBackStack()})
        }
        composable("ordens") {
            Column(Modifier.padding(20.dp)) {
                ListaOrdens({ id ->
                    navController.navigate("ordem/$id")
                })
                Spacer(Modifier.height(50.dp))
                Button({ navController.navigate("novaOrdem") }){Text("Cadastrar nova ordem")}
                Spacer(Modifier.height(20.dp))
                Button({ navController.popBackStack() }){Text("Voltar")}
            }
        }
        composable("novaOrdem") {
            FormularioOrdem { navController.popBackStack() }
        }
        composable("ordem/{id}") { entry ->
            val id = entry.savedStateHandle.get<String>("id")!!.toInt()
            val ordem = Dados.ordens.filter { it.id == id }[0]

            Column(Modifier.padding(20.dp)) {
                CompletoOrdem(ordem)
                Spacer(Modifier.height(20.dp))
                Button({ navController.popBackStack() }){Text("Voltar")}
            }
        }
    }
}