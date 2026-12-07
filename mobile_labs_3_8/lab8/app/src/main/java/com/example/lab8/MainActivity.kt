package com.example.lab8

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseApp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity : AppCompatActivity() {

    private val bAdd by lazy { findViewById<Button>(R.id.bAdd) }
    private val tvObserveFirebase by lazy { findViewById<TextView>(R.id.tvObserveFirebase) }
    private val etInput by lazy { findViewById<EditText>(R.id.etInput) }

    private var reference: DatabaseReference? = null

    private val valueListener = object : ValueEventListener {
        // Викликається при підписці та після кожної зміни даних у базі
        override fun onDataChange(snapshot: DataSnapshot) {
            val value = snapshot.getValue(String::class.java)
            tvObserveFirebase.text = getString(R.string.value_format, value.toString())
        }

        override fun onCancelled(error: DatabaseError) {
            tvObserveFirebase.text = error.message
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root))
        initUI()
    }

    override fun onStart() {
        super.onStart()
        reference?.addValueEventListener(valueListener)
    }

    override fun onStop() {
        reference?.removeEventListener(valueListener)
        super.onStop()
    }

    private fun initUI() {
        val url = getString(R.string.firebase_database_url)
        if (FirebaseApp.getApps(this).isEmpty() || url.contains("YOUR-PROJECT")) {
            tvObserveFirebase.setText(R.string.not_configured)
            bAdd.isEnabled = false
            return
        }
        reference = FirebaseDatabase.getInstance(url).getReference("data")
        bAdd.setOnClickListener { addText() }
    }

    private fun addText() {
        reference?.setValue(etInput.text.toString())
            ?.addOnFailureListener { tvObserveFirebase.text = it.message }
    }
}
