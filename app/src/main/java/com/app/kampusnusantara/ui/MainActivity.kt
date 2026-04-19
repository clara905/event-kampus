package com.app.kampusnusantara.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.app.kampusnusantara.R
import com.app.kampusnusantara.adapter.EventAdapter
import com.app.kampusnusantara.data.EventRepository

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewEvent)

        val events = EventRepository.getEvents()

        val adapter = EventAdapter(this, events)

        listView.adapter = adapter

        // klik item event
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedEvent = events[position]

            val intent = Intent(this, EventDetailActivity::class.java)
            intent.putExtra("namaEvent", selectedEvent.namaEvent)
            intent.putExtra("penyelenggara", selectedEvent.penyelenggara)
            intent.putExtra("tanggal", selectedEvent.tanggal)
            intent.putExtra("lokasi", selectedEvent.lokasi)
            intent.putExtra("deskripsi", selectedEvent.deskripsi)
            intent.putExtra("imageResId", selectedEvent.imageResId)

            startActivity(intent)

            listView.setOnItemClickListener { _, _, position, _ ->
                val selectedEvent = events[position]

                val intent = Intent(this, EventDetailActivity::class.java)
                intent.putExtra("event_id", selectedEvent.id)
                startActivity(intent)
            }
        }
    }
}