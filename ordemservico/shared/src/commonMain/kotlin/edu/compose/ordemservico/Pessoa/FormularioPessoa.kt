package edu.compose.ordemservico.Pessoa

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.compose.ordemservico.Dados
import ordemservico.shared.generated.resources.Res
import ordemservico.shared.generated.resources.save_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24
import org.jetbrains.compose.resources.painterResource


@Composable
fun FormularioPessoa(voltar: () -> Unit ) {
    var nome by remember { mutableStateOf("") }
    var nif by remember { mutableStateOf("") }
    Column(Modifier.padding(20.dp)) {
        TextField(nome,
            onValueChange = {
                nome = it
            }, label = { Text("Nome") })
        Spacer(Modifier.height(20.dp))
        TextField(nif,
            onValueChange = {
                if (it.length <= 9)
                    nif = it.filter { c -> c.isDigit()}
            }, label = { Text("NIF") })
        Spacer(Modifier.height(30.dp))
        Button({
            // Salvar
            val pessoa = Pessoa(nome, nif)
            Dados.salvarPessoa(pessoa)
            voltar()
        }) {
            Icon(painterResource(Res.drawable.save_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24), "Salvar")
            Text("Salvar e voltar")
        }
    }
}