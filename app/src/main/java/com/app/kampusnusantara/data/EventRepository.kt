package com.app.kampusnusantara.data

import com.app.kampusnusantara.R
import com.app.kampusnusantara.model.EventItem

object EventRepository {

    // DATA UTAMA
    fun getEvents(): List<EventItem> {
        return listOf(
            EventItem(
                id = 1,
                namaEvent = "Seminar Cyber Security",
                penyelenggara = "Himpunan Informatika",
                tanggal = "20 April 2026",
                lokasi = "Aula Kampus A",
                deskripsi = "Seminar tentang dasar dan tren terbaru cyber security.",
                imageResId = R.drawable.event_seminar,
                kategori = "Seminar"
            ),
            EventItem(
                id = 2,
                namaEvent = "Workshop Android Kotlin",
                penyelenggara = "UKM Programming",
                tanggal = "25 April 2026",
                lokasi = "Lab Komputer 2",
                deskripsi = "Belajar membuat aplikasi Android dari dasar menggunakan Kotlin.",
                imageResId = R.drawable.event_workshop,
                kategori = "Workshop"
            ),
            EventItem(
                id = 3,
                namaEvent = "Lomba UI/UX Design",
                penyelenggara = "BEM Fakultas",
                tanggal = "28 April 2026",
                lokasi = "Gedung Serbaguna",
                deskripsi = "Kompetisi desain UI/UX tingkat kampus.",
                imageResId = R.drawable.event_lomba,
                kategori = "Lomba"
            ),
            EventItem(
                id = 4,
                namaEvent = "Tech Talk AI & Machine Learning",
                penyelenggara = "Informatics Club",
                tanggal = "30 April 2026",
                lokasi = "Auditorium",
                deskripsi = "Diskusi perkembangan AI dan machine learning saat ini.",
                imageResId = R.drawable.event_ai,
                kategori = "Seminar"
            )
        )
    }

    // 🔥 TAMBAHAN: AMBIL EVENT BERDASARKAN ID
    fun getEventById(id: Int): EventItem? {
        return getEvents().find { it.id == id }
    }

    // 🔥 TAMBAHAN OPSIONAL: FILTER BY KATEGORI
    fun getEventsByCategory(kategori: String): List<EventItem> {
        return getEvents().filter { it.kategori == kategori }
    }
}