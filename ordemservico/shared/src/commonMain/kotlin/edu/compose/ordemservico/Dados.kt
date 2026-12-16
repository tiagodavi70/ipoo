package edu.compose.ordemservico

import edu.compose.ordemservico.Pessoa.Pessoa
import edu.compose.ordemservico.ordem.OrdemServico
import kotlinx.serialization.json.Json
import java.io.File

object Dados {
    val textoPessoas =
        if (File("dados/pessoas.json").exists())
            File("dados/pessoas.json").readText()
        else
            "[]"
    val pessoas = Json.decodeFromString<MutableList<Pessoa>>(textoPessoas)

    fun salvarPessoa(pessoa: Pessoa) {
        pessoas.add(pessoa)
        salvarTudo()
    }

    val textoOrdens =
        if (File("dados/ordens.json").exists())
            File("dados/ordens.json").readText()
        else
            "[]"
    val ordens = Json.decodeFromString<MutableList<OrdemServico>>(textoOrdens)

    fun salvarOrdem(ordem: OrdemServico) {
        ordens.add(ordem)
        salvarTudo()
    }

    fun salvarTudo() {
        File("dados/pessoas.json").writeText(Json.encodeToString(pessoas))
        File("dados/ordens.json").writeText(Json.encodeToString(ordens))
    }
}