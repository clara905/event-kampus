package com.app.kampusnusantara.model

data class EventItem(
    val id: Int,                 // Identifier unik untuk setiap event
    val namaEvent: String,      // Judul atau nama kegiatan
    val penyelenggara: String,  // Organisasi atau unit pelaksana
    val tanggal: String,        // Waktu pelaksanaan kegiatan
    val lokasi: String,         // Tempat berlangsungnya acara
    val deskripsi: String,      // Penjelasan detail mengenai acara
    val imageResId: Int,        // Resource ID untuk gambar lokal
    val kategori: String? = null // Opsional: Seminar, Lomba, Workshop
)