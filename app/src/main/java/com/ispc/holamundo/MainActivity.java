package com.ispc.holamundo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView mBienvenido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mBienvenido = findViewById(R.id.welcome);
        if (getIntent() !=null && getIntent().hasExtra("NOMBRE_USUARIO")) {
            String nombreUsuario = getIntent().getStringExtra("NOMBRE_USUARIO");
            mBienvenido.setText("¡Bienvenido/a " + nombreUsuario + "!");
        }
    }
}