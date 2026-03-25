package com.example.database

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.net.URI

class WelcomeActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_welcome2)

        val mail = intent.getStringExtra(SigninActivity.KEY1)
        val name = intent.getStringExtra(SigninActivity.KEY2)
        val usernameEditText = intent.getStringExtra(SigninActivity.KEY3)


        val videoView=findViewById<VideoView>(R.id.videoView)
        val uri = Uri.parse("android.resource://" + packageName + "/" + R.raw.video)
        videoView.setVideoURI(uri)
        videoView.start()
        videoView.setOnPreparedListener { mp ->
            mp.isLooping = true
        }

        val Welcome=findViewById<TextView>(R.id.welcome)
        val tvmail=findViewById<TextView>(R.id.tvmail)
        val tvid=findViewById<TextView>(R.id.tvid)

        Welcome.text= "welcome $name"
        tvmail.text="Mail: $mail"
        tvid.text="id: $usernameEditText"


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}