package com.example.lab6

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class Adapter : ListAdapter<SensorData, Adapter.ViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.list_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val tvX = itemView.findViewById<TextView>(R.id.tvX)
        private val tvY = itemView.findViewById<TextView>(R.id.tvY)
        private val tvZ = itemView.findViewById<TextView>(R.id.tvZ)

        fun bind(element: SensorData) {
            tvX.text = element.x.format(2)
            tvY.text = element.y.format(2)
            tvZ.text = element.z.format(2)
        }

        private fun Float.format(digits: Int) = "%.${digits}f".format(this)
    }

    private companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<SensorData>() {
            override fun areItemsTheSame(oldItem: SensorData, newItem: SensorData) =
                oldItem === newItem

            override fun areContentsTheSame(oldItem: SensorData, newItem: SensorData) =
                oldItem == newItem
        }
    }
}
