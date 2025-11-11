package com.example.formularioapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;

public class ConsultarActivity extends AppCompatActivity {

    private TextView txtResultados;
    private Button btnConsultar, btnVolver;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultar);

        txtResultados = findViewById(R.id.txtResultados);
        btnConsultar = findViewById(R.id.btnConsultar);
        btnVolver = findViewById(R.id.btnVolver);

        db = new DBHelper(this);

        // Acción de mostrar todos los usuarios
        btnConsultar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Cursor cursor = db.consultarUsuarios();
                StringBuilder resultados = new StringBuilder();

                if(cursor.getCount() == 0){
                    resultados.append("No hay usuarios guardados");
                } else {
                    while(cursor.moveToNext()){
                        int id = cursor.getInt(0);
                        String nombre = cursor.getString(1);
                        String correo = cursor.getString(2);

                        resultados.append("ID: ").append(id)
                                .append("\nNombre: ").append(nombre)
                                .append("\nCorreo: ").append(correo)
                                .append("\n------------------\n");
                    }
                }
                cursor.close();
                txtResultados.setText(resultados.toString());
            }
        });

        // Botón volver
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // volver al MainActivity
            }
        });
    }
}
