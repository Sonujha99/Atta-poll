package com.attapoll.auto

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        textView.text = "AttaPoll AI Auto Ready!"
        textView.textSize = 24f
        textView.setPadding(50, 100, 50, 50)
        setContentView(textView)
    }
}
