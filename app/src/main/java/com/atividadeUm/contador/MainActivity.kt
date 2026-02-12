package com.atividadeUm.contador

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var contador: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        contador = findViewById(R.id.contador)

    }

    fun menos(view: View){
        var x = contador.text.toString();
        var y = x.toInt();
        var r = y - 1;
        contador.text = r.toString();
    }

    fun mais(view: View){
        var x = contador.text.toString();
        var y = x.toInt();
        var r = y + 1;
        contador.text = r.toString();
    }

    fun resetar(){
        var x = 0;
        contador.text = x.toString();
    }

    fun confirmarResetar(view: View){
        mostrarConfirmacao();
    }

    fun mostrarConfirmacao(){
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Confirmação")
            .setMessage("Deseja resetar o contador?")
            .setPositiveButton("Sim") { _, _ ->
                resetar()
            }
            .setNegativeButton("Não") { _, _ ->

            }
            .create()

        dialog.show()
    }

}