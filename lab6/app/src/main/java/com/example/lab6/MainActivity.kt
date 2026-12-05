package com.example.lab6

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val adapter by lazy { Adapter() }
    private val rvList by lazy { findViewById<RecyclerView>(R.id.rvList) }
    private val list = mutableListOf<SensorData>()

    private var sensorManager: SensorManager? = null
    private var sensor: Sensor? = null

    private val listener = object : SensorEventListener {
        private var lastSubmitTime = 0L

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

        override fun onSensorChanged(event: SensorEvent) {
            val now = SystemClock.elapsedRealtime()
            if (now - lastSubmitTime > INTERVAL_MS) {
                list.add(SensorData(event.values[0], event.values[1], event.values[2]))
                adapter.submitList(list.toList()) {
                    rvList.scrollToPosition(list.lastIndex)
                }
                lastSubmitTime = now
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root))
        initUI()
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

    private fun initUI() {
        rvList.adapter = adapter
    }

    private fun initSensor() {
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensor = sensorManager?.getDefaultSensor(Sensor.TYPE_GRAVITY)
        if (sensor == null) {
            Toast.makeText(this, R.string.no_sensor, Toast.LENGTH_LONG).show()
        }
    }

    private companion object {
        /** Новий запис додається не частіше ніж раз на 3 секунди. */
        const val INTERVAL_MS = 3_000L
    }
}
