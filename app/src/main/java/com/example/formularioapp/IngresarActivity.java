package com.example.formularioapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class IngresarActivity extends AppCompatActivity {

    EditText edtNombre, edtCorreo;
    Button btnGuardar, btnVolver;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingresar);

        edtNombre = findViewById(R.id.edtNombre);
        edtCorreo = findViewById(R.id.edtCorreo);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVolver = findViewById(R.id.btnVolverMenu); // CORREGIDO

        db = new DBHelper(this);

        btnGuardar.setOnClickListener(v -> {
            String nombre = edtNombre.getText().toString().trim();
            String correo = edtCorreo.getText().toString().trim();

            if(nombre.isEmpty() || correo.isEmpty()){
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                db.insertarUsuario(nombre, correo);
                Toast.makeText(this, "Usuario guardado", Toast.LENGTH_SHORT).show();
                edtNombre.setText("");
                edtCorreo.setText("");
            }
        });

        btnVolver.setOnClickListener(v -> {
            finish(); // vuelve al MainActivity
        });
    }
}
