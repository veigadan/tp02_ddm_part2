package com.example.tp02_livros

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class DetalhesLivro : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detalheslivro)

        val tvTituloDetalhe = findViewById<TextView>(R.id.tvTituloDetalhe)
        val tvAutorDetalhe = findViewById<TextView>(R.id.tvAutorDetalhe)

        val tituloRecebido = intent.getStringExtra("EXTRA_TITULO")
        val autorRecebido = intent.getStringExtra("EXTRA_AUTOR")

        tvTituloDetalhe.text = tituloRecebido
        tvAutorDetalhe.text = autorRecebido
    }
}