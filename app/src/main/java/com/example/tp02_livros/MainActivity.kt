package com.example.tp02_livros

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTxtTitulo = findViewById<EditText>(R.id.etTitulo)
        val edtTxtAutor = findViewById<EditText>(R.id.etAutor)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val titulo = edtTxtTitulo.text.toString()
            val autor = edtTxtAutor.text.toString()

            if (titulo.isNotBlank() && autor.isNotBlank()) {
                val intent = Intent(this, DetalhesLivro::class.java)

                intent.putExtra("EXTRA_TITULO", titulo)
                intent.putExtra("EXTRA_AUTOR", autor)

                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}