package com.pico.spatialmvp

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = TextView(this).apply {
            text = "PICO Spatial MVP - Mock Ready"
            textSize = 20f
        }
        setContentView(view)
    }
}
