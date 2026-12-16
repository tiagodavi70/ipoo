package edu.compose.ordemservico.ordem

import androidx.compose.runtime.Composable
import edu.compose.ordemservico.Pessoa.Pessoa
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class OrdemServico(val id: Int, val categoria: String, var estado: String,
    val dataInicio: LocalDate, val responsavel: Pessoa
)