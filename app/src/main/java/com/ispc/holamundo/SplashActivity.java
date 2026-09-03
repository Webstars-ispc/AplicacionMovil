package com.ispc.holamundo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        //Temporizador
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                //intent hacia login
                Intent intent = new Intent(
                        SplashActivity.this, LoginActivity.class
                );
                startActivity(intent);
                finish();
            }
        }, 2500);
    }
}