package com.example.aplikasi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.net.Uri


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btlogin: Button = findViewById<Button>(R.id.btlogin)
        val btreg: Button = findViewById<Button>(R.id.btreg)
        val tvfor: TextView = findViewById<TextView>(R.id.tvfor)
        val tvfb: TextView = findViewById<TextView>(R.id.tvfb)


        //navigasi ke halaman register
        btreg.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
        //navigasi ke halaman forget
        tvfor.setOnClickListener {
            val intent = Intent(this, ForgetActivity::class.java)
            startActivity(intent)
        }
        //navigasi ke halaman login
        btlogin.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        //navigasi icon ke aplikasi facebook
        tvfb.setOnClickListener {
            //url facebook
            val facebookUrl = "https://www.facebook.com/"

            //intent ke facebook
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(facebookUrl)
            startActivity(intent)

        }

        }
}