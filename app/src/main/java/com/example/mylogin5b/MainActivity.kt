package com.example.mylogin5b

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5b.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val dbHelper = DBHelperAlumno(this)

        binding.btnLogin.setOnClickListener {
            val loginInput = binding.txtUsuario.text.toString()
            val passInput = binding.txtPassword.text.toString()
            //Abrir DB solo lectura
            val db = dbHelper.readableDatabase
            //Creamos los argumentos para la consulta como array
            val selectionArgs = arrayOf(loginInput, passInput)
            //Creamos variables cursor para ejecutar la consulta
            val cursor = db.rawQuery("SELECT * FROM usuarios WHERE userLogin = ? AND userPass = ?", selectionArgs)
            //Verificar si existe el usuario, moviendo el cursor al inicio
            if (cursor.moveToFirst()) {
                Toast.makeText(this, "El usuario existe", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this, "El usuario no existe", Toast.LENGTH_SHORT).show()
            }
            //Cerramos el cursor
            cursor.close()
            //Cerramos la DB
            db.close()
        }

        binding.tvRegistrarse.setOnClickListener {
            val intentRegistrar = Intent(this, MainActivityRegistrar::class.java)
            startActivity(intentRegistrar)
        }

    }
}