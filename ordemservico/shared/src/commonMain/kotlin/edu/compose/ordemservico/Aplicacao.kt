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
                Button({}) { Text("Ordens de serviço") }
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
    }
}