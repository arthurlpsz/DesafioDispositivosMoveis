package br.edu.fatecpg.desafiodispositivosmoveis.model

interface ItemDao {
    fun adicionarItem(item: Item)
    fun obterItens(): List<Item>
    fun removerItem(item: Item)
}