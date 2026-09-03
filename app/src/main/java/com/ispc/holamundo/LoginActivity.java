package com.ispc.holamundo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.View;

public class LoginActivity extends AppCompatActivity {

    private EditText cUsuario;
    private EditText cPassword;
    private Button cBtnlogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        cUsuario = findViewById(R.id.username);
        cPassword = findViewById(R.id.password);
        cBtnlogin = findViewById(R.id.btnlogin);

        cBtnlogin.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String usuario = cUsuario.getText().toString().trim();
                String password = cPassword.getText().toString().trim();

                if (!usuario.isEmpty() && !password.isEmpty()) {
                    Intent intent = new Intent(
                            LoginActivity.this,
                            MainActivity.class
                    );

                    intent.putExtra(
                            "NOMBRE_USUARIO",
                            usuario
                    );

                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(
                            LoginActivity.this,
                            "Por favor complete todos los campos.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}