package com.example.hire_my_idea

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import eightbitlab.com.blurview.BlurView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val blurView = findViewById<BlurView>(R.id.blurBottom)
        val blurFab = findViewById<BlurView>(R.id.fab)

        val rootView = window.decorView.findViewById<ViewGroup>(android.R.id.content)
        val windowBackground = window.decorView.background

        blurView.setupWith(rootView)
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(25f)

        blurFab.setupWith(rootView)
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(25f)
    }
}