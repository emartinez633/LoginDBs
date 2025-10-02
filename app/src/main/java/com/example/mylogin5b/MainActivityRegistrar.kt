package com.example.mylogin5b

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mylogin5b.databinding.ActivityMainBinding
import com.example.mylogin5b.databinding.ActivityMainRegistrarBinding

class MainActivityRegistrar : AppCompatActivity() {
    //Vincular vista Activity Main Registrar
    private lateinit var bindingRegis: ActivityMainRegistrarBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingRegis = ActivityMainRegistrarBinding.inflate(layoutInflater)
        val view = bindingRegis.root
        setContentView(view)

        val dbSerivicios = DBHelperAlumno(this)
        val db = dbSerivicios.writableDatabase
        val intentPrinci = Intent(this, MainActivity::class.java)

        bindingRegis.btnRegistrar.setOnClickListener {
            //Recolectar valores de la caja de texto
            val user = bindingRegis.txtNewUsuario.text.toString()
            val pass = bindingRegis.txtNewPassword.text.toString()
            val email = bindingRegis.txtCorreo.text.toString()
            val nombre = bindingRegis.txtNombre.text.toString()
            //Variables para colocar las llaves
            val newReg = ContentValues()
            newReg.put("userLogin", user)
            newReg.put("userPass", pass)
            newReg.put("userEmail", email)
            newReg.put("userNombre", nombre)

            val res = db.insert("usuarios", null, newReg)
            //Cerrar DB
            db.close()
            //Verificar si se realizo el registro
            if (res.toInt() == -1) {
                Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show()
            }else{
                //Limpiamos las cajas de texto
                bindingRegis.txtNewUsuario.text.clear()
                bindingRegis.txtNewPassword.text.clear()
                bindingRegis.txtCorreo.text.clear()
                bindingRegis.txtNombre.text.clear()
                Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
                startActivity(intentPrinci)
            }
        }

        bindingRegis.btnCancelar.setOnClickListener {
            startActivity(intentPrinci)
        }
    }
}