package com.example.myapplicationflame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Tab3Activity extends AppCompatActivity {

    TextView txtFrase;
    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab3);

        txtFrase = findViewById(R.id.txtFrase);

        actualizarReloj(); // <--- IMPORTANTE
    }

    private void actualizarReloj() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                String hora = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                        .format(new Date());

                txtFrase.setText("La hora es " + hora +
                        ", buen momento para escuchar ASTROWORLD 😎🔥");

                handler.postDelayed(this, 1000);
            }
        }, 1000);
    }

    // Botones
    public void siguiente(android.view.View v){
        startActivity(new Intent(this, Tab4Activity.class));
    }

    public void atras(android.view.View v){
        startActivity(new Intent(this, Tab2Activity.class));
    }

    public void volverMenu(android.view.View v){
        startActivity(new Intent(this, MenuActivity.class));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
