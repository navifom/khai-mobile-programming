package com.example.lab7

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root))

        val inputId = findViewById<EditText>(R.id.editId)
        val inputName = findViewById<EditText>(R.id.editName)
        val outputId = findViewById<TextView>(R.id.textViewShowId)
        val outputName = findViewById<TextView>(R.id.textViewShowName)

        val sharedPreferences: SharedPreferences =
            getSharedPreferences(PREFS_FILE, MODE_PRIVATE)

        // Збереження даних
        findViewById<Button>(R.id.save).setOnClickListener {
            val id = inputId.text.toString().toIntOrNull()
            if (id == null) {
                inputId.error = getString(R.string.error_id)
                return@setOnClickListener
            }
            val editor = sharedPreferences.edit()
            editor.putInt(KEY_ID, id)
            editor.putString(KEY_NAME, inputName.text.toString())
            editor.apply()
            Toast.makeText(this, R.string.saved, Toast.LENGTH_SHORT).show()
        }

        // Читання збережених даних
        findViewById<Button>(R.id.view).setOnClickListener {
            outputId.text = sharedPreferences.getInt(KEY_ID, 0).toString()
            outputName.text = sharedPreferences.getString(KEY_NAME, DEFAULT_NAME)
        }

        // Видалення даних
        findViewById<Button>(R.id.clear).setOnClickListener {
            val editor = sharedPreferences.edit()
            editor.clear()
            editor.apply()
            outputId.text = ""
            outputName.text = ""
            Toast.makeText(this, R.string.cleared, Toast.LENGTH_SHORT).show()
        }
    }

    private companion object {
        const val PREFS_FILE = "kotlinsharedpreference"
        const val KEY_ID = "id_key"
        const val KEY_NAME = "name_key"
        const val DEFAULT_NAME = "defaultname"
    }
}
