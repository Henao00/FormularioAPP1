package com.example.formularioapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ModificarActivity extends AppCompatActivity {

    EditText edtIdModificar, edtNombreNuevo, edtCorreoNuevo;
    Button btnModificar, btnVolver;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar);

        edtIdModificar = findViewById(R.id.edtIdModificar);
        edtNombreNuevo = findViewById(R.id.edtNombreNuevo);
        edtCorreoNuevo = findViewById(R.id.edtCorreoNuevo);
        btnModificar = findViewById(R.id.btnModificar);
        btnVolver = findViewById(R.id.btnVolverMenuModificar);

        db = new DBHelper(this);

        btnModificar.setOnClickListener(v -> {
            String idStr = edtIdModificar.getText().toString().trim();
            String nombre = edtNombreNuevo.getText().toString().trim();
            String correo = edtCorreoNuevo.getText().toString().trim();

            if(idStr.isEmpty() || nombre.isEmpty() || correo.isEmpty()){
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                try{
                    int id = Integer.parseInt(idStr);
                    db.modificarUsuario(id, nombre, correo);
                    Toast.makeText(this, "Usuario modificado", Toast.LENGTH_SHORT).show();
                    edtIdModificar.setText("");
                    edtNombreNuevo.setText("");
                    edtCorreoNuevo.setText("");
                } catch (NumberFormatException e){
                    Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}
