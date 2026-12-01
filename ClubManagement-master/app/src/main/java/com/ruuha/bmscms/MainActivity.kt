package com.ruuha.bmscms

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var login: Button
    private lateinit var register: Button
    private lateinit var heading: TextView
    private lateinit var subheading: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        heading = findViewById(R.id.textView14) as TextView
        val typeFace1 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        heading.typeface = typeFace1

        subheading = findViewById(R.id.textView) as TextView
        val typeFace2 = Typeface.createFromAsset(assets, "fonts/Raleway-Thin.ttf")
        subheading.typeface = typeFace2

        login = findViewById(R.id.login) as Button
        register = findViewById(R.id.Register) as Button

        login.setOnClickListener {
            val go = Intent(this@MainActivity, LoginPage::class.java)
            startActivity(go)
        }

        register.setOnClickListener {
            val go2 = Intent(this@MainActivity, RegisterPageCopy::class.java)
            startActivity(go2)
        }
    }
}
