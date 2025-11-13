package com.example.myapplicationflame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
    }

    public void abrirTab1(View v) { startActivity(new Intent(this, Tab1Activity.class)); }
    public void abrirTab2(View v) { startActivity(new Intent(this, Tab2Activity.class)); }
    public void abrirTab3(View v) { startActivity(new Intent(this, Tab3Activity.class)); }
    public void abrirTab4(View v) { startActivity(new Intent(this, Tab4Activity.class)); }
}
