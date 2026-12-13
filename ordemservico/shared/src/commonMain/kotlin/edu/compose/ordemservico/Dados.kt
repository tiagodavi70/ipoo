package edu.compose.ordemservico

import edu.compose.ordemservico.Pessoa.Pessoa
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

    fun salvarTudo() {
        File("dados/pessoas.json").writeText(Json.encodeToString(pessoas))
    }
}