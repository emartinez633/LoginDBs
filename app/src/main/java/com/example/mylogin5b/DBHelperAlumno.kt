package com.example.mylogin5b

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelperAlumno(context: Context) : SQLiteOpenHelper(context, DB_name, null, DB_version){

    companion object{
        private val DB_version = 1
        private val DB_name = "dbSerivicios"
        private val nomTable = "usuarios"
        private val keyId = "id"
        private val ursLogin = "userLogin"
        private val ursPass = "userPass"
        private val ursEmail = "userEmail"
        private val ursNombre = "userNombre"
    }
    //Crear Tabla
    val sqlCreate: String = "CREATE TABLE $nomTable ($keyId INTEGER PRIMARY KEY AUTOINCREMENT, $ursLogin TEXT NOT NULL, $ursPass TEXT NOT NULL, $ursEmail TEXT NOT NULL, $ursNombre TEXT NOT NULL)"

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(sqlCreate)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $nomTable")
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onUpgrade(db, oldVersion, newVersion)
    }

}
