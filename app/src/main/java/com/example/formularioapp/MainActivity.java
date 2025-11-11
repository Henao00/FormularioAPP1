package com.example.formularioapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnIngresar, btnConsultar, btnModificar, btnEliminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIngresar = findViewById(R.id.btnIngresar);
        btnConsultar = findViewById(R.id.btnConsultar);
        btnModificar = findViewById(R.id.btnModificar);
        btnEliminar = findViewById(R.id.btnEliminar);

        btnIngresar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, IngresarActivity.class)));

        btnConsultar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ConsultarActivity.class)));

        btnModificar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ModificarActivity.class)));

        btnEliminar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, EliminarActivity.class)));
    }
}
