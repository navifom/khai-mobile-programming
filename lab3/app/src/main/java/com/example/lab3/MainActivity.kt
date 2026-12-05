package com.example.lab3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/** Каркас Dashboard для гіроскопа. Отримання даних реалізується в ЛР №4. */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root), darkIcons = false)

        findViewById<Button>(R.id.bSensors).setOnClickListener {
            startActivity(Intent(this, SensorListActivity::class.java))
        }
    }
}
