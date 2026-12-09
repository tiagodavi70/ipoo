package edu.compose.aula10.ordem

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

object Ordem {
    val textoFicheiro =
        if (File("data/ordens.json").exists())
            File("data/ordens.json").readText()
        else
            "[]"
    val ordens = Json.decodeFromString<MutableList<OrdemServico>>(textoFicheiro)

    fun salvarOrdens(ordem: OrdemServico) {
        ordens.add(ordem)
        val texto = Json.encodeToString(ordens)
        //println(File("data/ordens.json").absolutePath)
        File("data/ordens.json").writeText(texto)
    }
}