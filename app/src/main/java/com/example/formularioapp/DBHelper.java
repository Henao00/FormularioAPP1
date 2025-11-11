package com.example.formularioapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "FormularioDB";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "correo TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    public void insertarUsuario(String nombre, String correo) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("INSERT INTO usuarios(nombre, correo) VALUES(?, ?)",
                new Object[]{nombre, correo});
    }

    public Cursor consultarUsuarios() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM usuarios", null);
    }

    public void modificarUsuario(int id, String nombre, String correo) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("UPDATE usuarios SET nombre = ?, correo = ? WHERE id = ?",
                new Object[]{nombre, correo, id});
    }

    public void eliminarUsuario(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM usuarios WHERE id = ?", new Object[]{id});
    }
}
