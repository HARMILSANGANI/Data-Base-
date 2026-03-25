package com.example.database

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase


class MainActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val signupbutton=findViewById<Button>(R.id.signupbutton)
        val etmail=findViewById<EditText>(R.id.etmail)
        val etname=findViewById<EditText>(R.id.etname)
        val etpassword=findViewById<EditText>(R.id.etpassword)
        val etid=findViewById<EditText>(R.id.etid)

        val tvsignintext = findViewById<TextView>(R.id.tvsignin)

        tvsignintext.setOnClickListener {
            val openSigninActivity = Intent(this, SigninActivity::class.java)
            startActivity(openSigninActivity)
        }

        signupbutton.setOnClickListener {
            val name=etname.text.toString()
            val mail=etmail.text.toString()
            val uniqueid=etid.text.toString()
            val password=etpassword.text.toString()

            val user = User(name,mail,password,uniqueid)
            database= FirebaseDatabase.getInstance().getReference("Users")

            database.child(uniqueid).setValue(user).addOnSuccessListener {
                etname.text.clear()
                etid.text.clear()
                etmail.text.clear()
                etpassword.text.clear()
                Toast.makeText(this,"User Registered", Toast.LENGTH_SHORT).show()

            }.addOnFailureListener {
                Toast.makeText(this," Failed", Toast.LENGTH_SHORT).show()
            }

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}