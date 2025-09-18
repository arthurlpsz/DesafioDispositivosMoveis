package br.edu.fatecpg.desafiodispositivosmoveis.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.desafiodispositivosmoveis.R
import br.edu.fatecpg.desafiodispositivosmoveis.adapter.ItemAdapter
import br.edu.fatecpg.desafiodispositivosmoveis.model.Item
import br.edu.fatecpg.desafiodispositivosmoveis.model.ItemDaoImpl

class ListaItensActivity : AppCompatActivity(R.layout.activity_lista_itens) {
    private val dao = ItemDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_itens)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val rvItens = findViewById<RecyclerView>(R.id.rv_itens)
        val itens = dao.obterItens()
        rvItens.layoutManager = LinearLayoutManager(this)
        rvItens.adapter = ItemAdapter(itens)
    }
}