package com.example.holamundo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Enlaza con el diseño XML modificado

        TextView tvBienvenida = findViewById(R.id.tvBienvenida);

        String nombreUsuario = getIntent().getStringExtra("EXTRA_USUARIO");

        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
            tvBienvenida.setText("¡Bienvenido/a, " + nombreUsuario + "!");
        }
    }
}