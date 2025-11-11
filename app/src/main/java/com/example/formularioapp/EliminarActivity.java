package com.example.formularioapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EliminarActivity extends AppCompatActivity {

    EditText edtIdEliminar;
    Button btnEliminar, btnVolver;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eliminar);

        edtIdEliminar = findViewById(R.id.edtIdEliminar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnVolver = findViewById(R.id.btnVolverMenu);

        db = new DBHelper(this);

        btnEliminar.setOnClickListener(v -> {
            String idStr = edtIdEliminar.getText().toString().trim();
            if(idStr.isEmpty()){
                Toast.makeText(this, "Ingrese un ID válido", Toast.LENGTH_SHORT).show();
                return;
            }

            try{
                int id = Integer.parseInt(idStr);
                db.eliminarUsuario(id);
                Toast.makeText(this, "Usuario eliminado", Toast.LENGTH_SHORT).show();
                edtIdEliminar.setText("");
            } catch(NumberFormatException e){
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}

