package com.example.myapplicationflame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {
    EditText usuario, contrasena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        usuario = findViewById(R.id.editUsuario);
        contrasena = findViewById(R.id.editContrasena);
    }

    public void iniciarSesion(View v) {
        String user = usuario.getText().toString();
        String pass = contrasena.getText().toString();

        if (user.equals("admin") && pass.equals("1234")) {
            startActivity(new Intent(this, MenuActivity.class));
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }
}
