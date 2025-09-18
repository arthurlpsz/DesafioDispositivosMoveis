package br.edu.fatecpg.desafiodispositivosmoveis.model

import androidx.recyclerview.widget.LinearLayoutManager

data class Item (
    val nome:String = "",
    val valor:Int = 0
) {
    companion object {
        lateinit var layoutManager: LinearLayoutManager
    }
}