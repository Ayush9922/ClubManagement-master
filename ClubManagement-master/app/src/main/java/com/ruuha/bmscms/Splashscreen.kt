package com.ruuha.bmscms

import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.animation.AnimationUtils
import android.widget.ImageView

class Splashscreen : AppCompatActivity() {

    private lateinit var splashThread: Thread
    private lateinit var imageView: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splashscreen)

        imageView = findViewById(R.id.splash) as ImageView
        imageView.scaleType = ImageView.ScaleType.FIT_XY

        val animation = AnimationUtils.loadAnimation(this, R.anim.translate)
        imageView.startAnimation(animation)

        splashThread = object : Thread() {
            override fun run() {
                try {
                    var waited = 0
                    while (waited < 3500) {
                        sleep(100)
                        waited += 100
                    }
                    val intent = Intent(this@Splashscreen, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
                    startActivity(intent)
                    finish()
                } catch (e: InterruptedException) {
                    // do nothing
                } finally {
                    finish()
                }
            }
        }
        splashThread.start()
    }
}
