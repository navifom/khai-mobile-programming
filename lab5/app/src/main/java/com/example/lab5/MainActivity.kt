package com.example.lab5

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val adapter by lazy { Adapter() }
    private val bAdd by lazy { findViewById<Button>(R.id.bAdd) }
    private val etNewElement by lazy { findViewById<EditText>(R.id.etNewElement) }
    private val rvList by lazy { findViewById<RecyclerView>(R.id.rvList) }

    private val list = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        applySystemBarsPadding(findViewById<View>(R.id.root))
        savedInstanceState?.getStringArrayList(KEY_LIST)?.let { list.addAll(it) }
        initUI()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList(KEY_LIST, ArrayList(list))
    }

    private fun initUI() {
        rvList.adapter = adapter
        adapter.submitList(list.toList())

        bAdd.setOnClickListener {
            val text = etNewElement.text.toString().trim()
            if (text.isNotEmpty()) {
                list.add(text)
                // Передається копія списку, щоб DiffUtil побачив зміни
                adapter.submitList(list.toList()) {
                    rvList.scrollToPosition(list.lastIndex)
                }
                etNewElement.text.clear()
            }
        }
    }

    private companion object {
        const val KEY_LIST = "list"
    }
}
