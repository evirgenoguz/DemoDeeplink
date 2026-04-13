package com.evirgenoguz.demodeeplink

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        showDeepLink(intent)
    }

    private fun showDeepLink(intent: Intent?) {
        val tvDeeplinkUri = findViewById<TextView>(R.id.tvDeeplinkUri)
        val uri = intent?.getStringExtra("deeplink_uri")
            ?: intent?.takeIf { it.action == Intent.ACTION_VIEW }?.data?.toString()
        tvDeeplinkUri.text = uri ?: "—"
    }
}
