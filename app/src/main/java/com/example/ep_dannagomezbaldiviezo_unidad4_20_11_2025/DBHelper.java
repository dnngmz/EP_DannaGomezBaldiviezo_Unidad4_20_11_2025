package com.example.ep_dannagomezbaldiviezo_unidad4_20_11_2025;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(@Nullable Context context) {
        super (context, "Empresa.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla Empresa
        db.execSQL ("CREATE TABLE empresas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL," +
                "telefono TEXT, " +
                "domicilio TEXT, " +
                "observaciones TEXT, " +
                "contacto TEXT, " +
                "abreviatura TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS empresas");
        onCreate(db);
    }

    public boolean insertarEmpresa (Empresa empresa) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id", empresa.getIdEmpresa());
        values.put("nombre", empresa.getNombre());
        values.put("telefono", empresa.getTelefono());
        values.put("domicilio", empresa.getDomicilio());
        values.put("observaciones", empresa.getObservaciones());
        values.put("contacto", empresa.getContacto());
        values.put("abreviatura", empresa.getAbreviatura());

        long resultado = db.insert("empresas", null, values);
        return resultado != -1;
    }

    public ArrayList<Empresa> obtenerEmpresas() {
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM empresas", null);

        if (cursor.moveToFirst()) {
            do {
                Empresa empresa = new Empresa();
                empresa.setNombre(cursor.getString(1));
                empresa.setTelefono(cursor.getString(2));
                empresa.setDomicilio(cursor.getString(3));
                empresa.setObservaciones(cursor.getString(4));
                empresa.setContacto(cursor.getString(5));
                empresa.setAbreviatura(cursor.getString(6));

                lista.add(empresa);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
