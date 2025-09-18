package br.edu.fatecpg.desafiodispositivosmoveis.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.fatecpg.desafiodispositivosmoveis.R
import br.edu.fatecpg.desafiodispositivosmoveis.model.Item
import br.edu.fatecpg.desafiodispositivosmoveis.model.ItemDaoImpl

class MainActivity : AppCompatActivity() {
    private val dao = ItemDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNomeItem = findViewById<EditText>(R.id.edt_txt_nome)
        val edtValorItem = findViewById<EditText>(R.id.edt_txt_valor)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        btnCadastrar.setOnClickListener {
            val nome = edtNomeItem.text.toString()
            val valor = edtValorItem.text.toString().toInt()
            dao.adicionarItem(Item(nome, valor))
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Item cadastrado com sucesso!")
            builder.setMessage("Cadastro Ok!")
            val alert = builder.create()
            alert.show()
            edtNomeItem.text.clear()
            edtValorItem.text.clear()
        }
    }
}