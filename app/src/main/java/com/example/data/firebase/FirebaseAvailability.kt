package com.example.data.firebase

import com.google.firebase.FirebaseApp

/**
 * Firebase hanya terkonfigurasi bila ada file google-services.json di build.
 * Tanpa file itu, FirebaseApp tidak ter-init dan SEMUA pemanggilan Firebase
 * (mis. Firebase.auth) langsung melempar IllegalStateException — aplikasi
 * force close di layar pertama. Pakai pengecekan ini sebelum menyentuh
 * Firebase apa pun agar aplikasi bisa menampilkan layar penjelasan,
 * bukan crash.
 */
object FirebaseAvailability {
    fun isConfigured(): Boolean {
        return try {
            FirebaseApp.getInstance()
            true
        } catch (_: IllegalStateException) {
            false
        }
    }
}
