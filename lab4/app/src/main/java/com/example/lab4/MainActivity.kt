package com.example.lab4

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val tvX by lazy { findViewById<TextView>(R.id.tvX) }
    private val tvY by lazy { findViewById<TextView>(R.id.tvY) }
    private val tvZ by lazy { findViewById<TextView>(R.id.tvZ) }

    private var sensorManager: SensorManager? = null
    private var sensor: Sensor? = null

    private val listener = object : SensorEventListener {
        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

        override fun onSensorChanged(event: SensorEvent) {
            tvX.text = event.values[0].format(DIGITS)
            tvY.text = event.values[1].format(DIGITS)
            tvZ.text = event.values[2].format(DIGITS)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root), darkIcons = false)
        initSensor()
    }

    override fun onResume() {
        super.onResume()
        sensor?.let {
            sensorManager?.registerListener(listener, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        sensorManager?.unregisterListener(listener)
        super.onPause()
    }

    private fun initSensor() {
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensor = sensorManager?.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        if (sensor == null) {
            findViewById<TextView>(R.id.tvTitle).setText(R.string.no_gyroscope)
        }
    }

    private fun Float.format(digits: Int) = "%.${digits}f".format(this)

    private companion object {
        /** Кількість знаків після коми. */
        const val DIGITS = 4
    }
}
