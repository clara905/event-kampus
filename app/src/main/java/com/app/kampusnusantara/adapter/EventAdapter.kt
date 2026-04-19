package com.app.kampusnusantara.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.app.kampusnusantara.R
import com.app.kampusnusantara.model.EventItem

class EventAdapter(
    context: Context,
    private val list: List<EventItem>
) : ArrayAdapter<EventItem>(context, 0, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_event, parent, false)

        val event = list[position]

        val img = view.findViewById<ImageView>(R.id.imgEvent)
        val nama = view.findViewById<TextView>(R.id.tvNamaEvent)
        val penyelenggara = view.findViewById<TextView>(R.id.tvPenyelenggara)
        val tanggal = view.findViewById<TextView>(R.id.tvTanggal)

        img.setImageResource(event.imageResId)
        nama.text = event.namaEvent
        penyelenggara.text = event.penyelenggara
        tanggal.text = event.tanggal

        return view
    }
}