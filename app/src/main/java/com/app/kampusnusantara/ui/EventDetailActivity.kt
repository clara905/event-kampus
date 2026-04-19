package com.app.kampusnusantara.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.app.kampusnusantara.data.EventRepository
import com.app.kampusnusantara.R

class EventDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_detail)

        val img = findViewById<ImageView>(R.id.imgDetail)
        val nama = findViewById<TextView>(R.id.tvNama)
        val kategori = findViewById<TextView>(R.id.tvKategori)
        val penyelenggara = findViewById<TextView>(R.id.tvPenyelenggara)
        val tanggal = findViewById<TextView>(R.id.tvTanggal)
        val lokasi = findViewById<TextView>(R.id.tvLokasi)
        val deskripsi = findViewById<TextView>(R.id.tvDeskripsi)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)

        val eventId = intent.getIntExtra("event_id", -1)
        val event = EventRepository.getEventById(eventId)

        if (event != null) {
            img.setImageResource(event.imageResId)
            nama.text = event.namaEvent
            kategori.text = "Kategori: ${event.kategori}"
            penyelenggara.text = "Penyelenggara: ${event.penyelenggara}"
            tanggal.text = "Tanggal: ${event.tanggal}"
            lokasi.text = "Lokasi: ${event.lokasi}"
            deskripsi.text = event.deskripsi

            // 🔥 tombol daftar event
            btnDaftar.setOnClickListener {
                Toast.makeText(
                    this,
                    "Berhasil daftar ke ${event.namaEvent}",
                    Toast.LENGTH_SHORT
                ).show()
            }

        } else {
            Toast.makeText(this, "Event tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}