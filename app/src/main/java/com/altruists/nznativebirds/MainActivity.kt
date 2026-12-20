package com.altruists.nznativebirds

import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, true)

        window.navigationBarColor = Color.parseColor("#F5F8F2")
        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = true

        setContentView(R.layout.activity_main)

        findViewById<LinearLayout>(R.id.btnKiwi).setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnTui).setOnClickListener {
            startActivity(Intent(this, ThirdActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnKaka).setOnClickListener {
            startActivity(Intent(this, FourthActivity::class.java))
        }
    }
}