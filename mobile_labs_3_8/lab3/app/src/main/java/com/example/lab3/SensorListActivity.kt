package com.example.lab3

import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/** Список усіх датчиків мобільного пристрою. */
class SensorListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor_list)
        val textView = findViewById<TextView>(R.id.textView)
        applySystemBarsPadding(textView)

        val sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        val deviceSensors: List<Sensor> = sensorManager.getSensorList(Sensor.TYPE_ALL)

        textView.movementMethod = ScrollingMovementMethod()
        textView.text = if (deviceSensors.isEmpty()) {
            getString(R.string.no_sensors)
        } else {
            deviceSensors.joinToString("\n\n")
        }
    }
}
