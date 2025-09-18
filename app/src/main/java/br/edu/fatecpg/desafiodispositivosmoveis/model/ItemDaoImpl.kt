package br.edu.fatecpg.desafiodispositivosmoveis.model

class ItemDaoImpl: ItemDao {
    companion object {
        private val itens = mutableListOf<Item>()
    }

    override fun adicionarItem(item: Item) {
        itens.add(item)
    }

    override fun obterItens(): List<Item> {
        return itens
    }

    override fun removerItem(item: Item) {
        TODO("Not yet implemented")
    }

}