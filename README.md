# Tugas Praktikum Pertemuan 2 - Pengembangan Aplikasi Mobile News Feed Simulator - Kotlin Multiplatform

**Nama:** Choirunnisa Syawaldina
**NIM:** 123140136  
**Kelas:** Pengembangan Aplikasi Mobile RB Teknik Informatika - Institut Teknologi Sumatera (ITERA)  

---

##  Deskripsi Proyek
Proyek ini adalah aplikasi simulasi *News Feed* yang dibangun menggunakan **Kotlin Multiplatform (KMP)** dan **Compose Multiplatform**. Proyek ini mendemonstrasikan implementasi pemrograman reaktif menggunakan **Kotlin Flow** dan pengelolaan tugas *asynchronous* menggunakan **Coroutines** sesuai dengan kurikulum praktikum.

##  Fitur Utama
Aplikasi ini telah memenuhi seluruh kriteria penilaian tugas praktikum:

1.  **Flow Data Simulator:** Simulasi pancaran data berita baru setiap **2 detik** menggunakan `flow { ... }` builder dan fungsi `delay(2000)`.
2.  **Interactive Filtering:** Pengguna dapat menyaring berita berdasarkan kategori (Semua, Teknologi, Lifestyle) menggunakan operator `.filter` yang bekerja secara dinamis melalui `flatMapLatest`.
3.  **Data Transformation:** Mengimplementasikan operator `.map` untuk mentransformasi judul berita menjadi format **UPPERCASE** sebelum ditampilkan di UI.
4.  **State Management (StateFlow):** Menggunakan `MutableStateFlow` untuk menyimpan status jumlah berita yang sudah dibaca secara reaktif dan konsisten.
5.  **Asynchronous Programming:** Menggunakan Coroutines dengan pola `async/await` di dalam `suspend function` untuk mensimulasikan pengambilan detail berita tanpa memblokir *Main Thread*.

## Teknis & Bonus
* **Error Handling:** Implementasi operator `.catch` pada Flow untuk menangani *exception* dan menjaga stabilitas aplikasi.
* **Unit Testing (+10% Bonus):** Tersedia pengujian otomatis menggunakan `runTest` untuk memvalidasi logika reaktif dan *asynchronous* pada folder `commonTest`.
* **Clean Architecture:** Pemisahan logika yang jelas antara *Repository*, *ViewModel*, dan *UI (Compose)*.

## 📸 Screenshots
<img width="374" height="838" alt="Screenshot 2026-02-19 110937" src="https://github.com/user-attachments/assets/2b7c81a4-a4c0-4d0c-8ae5-dc9cb0aae953" />

* **Unit Test**
<img width="1920" height="1200" alt="Screenshot 2026-02-19 110823" src="https://github.com/user-attachments/assets/4e8084b3-f1fc-41ec-a054-1cce9e1f17f0" />


##  Cara Menjalankan Project
1.  **Clone** repositori ini ke direktori lokal kamu.
2.  Buka proyek menggunakan **Android Studio** (Versi Ladybug atau lebih baru).
3.  Lakukan **Gradle Sync** untuk mengunduh dependensi Coroutines dan Compose.
4.  Pilih modul **`composeApp`** dan jalankan pada emulator Android atau perangkat fisik.

##  Cara Menjalankan Unit Test
1.  Buka folder src/commonTest/kotlin/id/ac/nim123140136/newsfeed/.
2.  Klik kanan pada file NewsTest.kt.
3.  Pilih **Run 'NewsTest'**.
4.  Hasil pengujian akan muncul di tab Run di bagian bawah Android Studio.

---
© 2026 Informatika ITERA - Tugas 2 Pengembangan Aplikasi Mobile
