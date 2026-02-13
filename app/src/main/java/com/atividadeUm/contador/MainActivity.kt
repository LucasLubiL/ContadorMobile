package com.atividadeUm.contador

import android.health.connect.datatypes.units.Velocity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var contador: TextView
    private lateinit var velocidade: TextView;
    private lateinit var x1: Button;
    private lateinit var x2: Button;
    private lateinit var x5: Button;
    private lateinit var btnMenos: Button;
    private var speed = 1;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        contador = findViewById(R.id.contador);
        velocidade = findViewById(R.id.velocidade);
        btnMenos = findViewById(R.id.menos);

        x1 = findViewById(R.id.x1);
        x2 = findViewById(R.id.x2);
        x5 = findViewById(R.id.x5);

        x1.isEnabled = false;
        btnMenos.isEnabled = false;
        btnMenos.alpha = 0.5f;

    }

    fun menos(view: View){
        var x = contador.text.toString();
        var y = x.toInt();
        var r = y - speed;
        if(r < 1){
            btnMenos.isEnabled = false;
            btnMenos.alpha = 0.5f;
            contador.text = "0";
        }else if(r > 0){
            btnMenos.isEnabled = true;
            contador.text = r.toString();
        }
    }

    fun mais(view: View){
        btnMenos.isEnabled = true;
        btnMenos.alpha = 1.0f;
        var x = contador.text.toString();
        var y = x.toInt();
        var r = y + speed;
        contador.text = r.toString();
    }

    fun resetar(){
        var x = 0;
        btnMenos.isEnabled = false;
        btnMenos.alpha = 0.5f;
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

    fun acaoVelocidade(view: View) {
        when (view.id) {
            R.id.x1 -> {
                x1.isEnabled = false;
                x2.isEnabled = true;
                x5.isEnabled = true;
                speed = 1;
                velocidade.text = "x 1";
            }

            R.id.x2 -> {
                x1.isEnabled = true;
                x2.isEnabled = false;
                x5.isEnabled = true;
                speed = 2;
                velocidade.text = "x 2";
            }

            R.id.x5 -> {
                x1.isEnabled = true;
                x2.isEnabled = true;
                x5.isEnabled = false;
                speed = 5;
                velocidade.text = "x 5";
            }
        }
    }

}