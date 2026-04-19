package com.app.kampusnusantara.ui

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.app.kampusnusantara.R
import com.app.kampusnusantara.adapter.EventAdapter
import com.app.kampusnusantara.data.EventRepository

class EventListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_list)

        val listView = findViewById<ListView>(R.id.listViewEvent)

        val adapter = EventAdapter(
            this,
            EventRepository.getEvents()
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val event = EventRepository.getEvents()[position]
            // TODO: buka detail kalau mau
        }
    }
}