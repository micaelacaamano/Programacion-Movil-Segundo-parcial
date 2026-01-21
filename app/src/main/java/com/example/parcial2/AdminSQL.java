package com.example.parcial2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AdminSQL extends SQLiteOpenHelper {
    public AdminSQL(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("create table clientes (nombre TEXT, dni Integer primary key, email TEXT, habitacion TEXT, noches Integer, total Integer)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {

        db.execSQL("Drop table if exists clientes");
        db.execSQL("create table clientes (nombre TEXT, dni Integer primary key, email TEXT, habitacion TEXT, noches Integer, total Integer)");
    }
}
