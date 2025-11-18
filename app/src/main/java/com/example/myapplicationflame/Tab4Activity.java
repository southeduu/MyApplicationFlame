package com.example.myapplicationflame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Tab4Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab4); // Usa el nuevo diseño
    }

    public void atras(View v) {
        startActivity(new Intent(this, Tab3Activity.class));
    }

    public void volverMenu(View v) {
        startActivity(new Intent(this, MenuActivity.class));
    }
}
