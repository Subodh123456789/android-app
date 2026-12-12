package com.example.androidstarter

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        TextView(this).apply {
            text = "Android starter is running"
            textSize = 20f
            gravity = Gravity.CENTER
        }.also(::setContentView)
    }
}
