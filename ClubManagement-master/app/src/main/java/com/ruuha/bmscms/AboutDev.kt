package com.ruuha.bmscms

import android.graphics.Typeface
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.TextView

class AboutDev : AppCompatActivity() {

    private lateinit var tv1: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.about)

        tv1 = findViewById(R.id.textView7) as TextView
        val typeFace1 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv1.typeface = typeFace1
    }
}
