package ru.stepanova.isp14

import android.os.Bundle
import android.app.Activity
import android.view.animation.AnimationUtils
import android.widget.ImageView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val snowAnimation = AnimationUtils.loadAnimation(this, R.anim.snow_fall)

        val snow1: ImageView = findViewById(R.id.snow1)
        val snow2: ImageView = findViewById(R.id.snow2)
        val snow3: ImageView = findViewById(R.id.snow3)

        snow1.startAnimation(snowAnimation)
        snow2.startAnimation(snowAnimation)
        snow3.startAnimation(snowAnimation)
    }
}