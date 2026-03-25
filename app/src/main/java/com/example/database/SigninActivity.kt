package com.example.database

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.database.SigninActivity.Companion.KEY1
import com.example.database.SigninActivity.Companion.KEY2
import com.example.database.SigninActivity.Companion.KEY3
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SigninActivity : AppCompatActivity() {

    lateinit var databaseReference: DatabaseReference
    companion object{
        const val KEY1="com.example.database.mail"
        const val KEY2="com.example.database.name"
        const val KEY3="com.example.database.usernameEditText"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)

        val btnsignin=findViewById<Button>(R.id.btnsignin)
        val usernameEditText=findViewById<TextInputEditText>(R.id.usernameEditText)

        btnsignin.setOnClickListener {
            val username=usernameEditText.text.toString()
            if(username.isNotEmpty()){
                readData(username)
            }else{
                Toast.makeText(this,"Please enter user id", Toast.LENGTH_SHORT).show()
            }
        }//on create method over

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}//on create method over

    private fun SigninActivity.readData(usernameEditText: String) {
        databaseReference= FirebaseDatabase.getInstance().getReference("Users")

        databaseReference.child(usernameEditText).get().addOnSuccessListener {
            //if user exist or not
            if (it.exists()){
                //Welcome user in your app, with intent and also pass
                val email=it.child("email").value
                val name=it.child("name").value
                val uniqueid=it.child("uniqueid").value

                val intentWelcome = Intent(this, WelcomeActivity2::class.java)
                intentWelcome.putExtra(KEY1,email.toString())
                intentWelcome.putExtra(KEY2,name.toString())
                intentWelcome.putExtra(KEY3,usernameEditText.toString())
                startActivity(intentWelcome)
            }else{
                Toast.makeText(this,"User does not exist", Toast.LENGTH_SHORT).show()
            }
        }
    }

