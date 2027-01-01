# Pustaka · Pengurutan dan Pencarian Tahun Terbit Buku

**[Buka simulasi Pustaka ↗](https://aryagusti1141-commits.github.io/pustaka-kelompok-2/)** · [Unduh proyek IntelliJ (.zip)](https://aryagusti1141-commits.github.io/pustaka-kelompok-2/Pustaka-IntelliJ.zip) · [Lihat kode Java](source%20code/src/DataGenerator.java) · [Lihat algoritma web](pustaka.js)

Berapa banyak buku yang perlu diperiksa untuk menemukan satu tahun terbit? Saat mencari **2010** pada 100 data terurut, Linear Search memeriksa 47 elemen dan Fibonacci Search hanya 5. Keduanya menemukan tahun yang sama di indeks 46.

Pustaka membandingkan Quick Sort tiga arah dengan Bubble Sort serta Linear Search dengan Fibonacci Search. Pengguna dapat mengubah ukuran dan urutan data, mencoba tahun pencarian, lalu membandingkan hasilnya dengan pengukuran Java.

## Kelompok 2 · Kelas E

**Tugas Besar Algoritma dan Pemrograman**  
Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang

| Nama anggota | NIM |
| :--- | :--- |
| Muhammad Rasya Islamiyah Saputra | `202510370110185` |
| Arya Gusti Pramuditya | `202510370110217` |
| Muhammad Rafi Ardiansyah | `202510370110199` |

## Mencoba simulasi

1. Buka [website Pustaka](https://aryagusti1141-commits.github.io/pustaka-kelompok-2/) dan pilih tab **Simulasi**.
2. Pilih jumlah data dan urutan awal, masukkan tahun terbit, lalu klik **Jalankan simulasi**.
3. Bandingkan 10 elemen pertama sebelum dan sesudah pengurutan. Kedua algoritma pencarian memakai data yang sudah diurutkan secara menaik.
4. Buka **Hasil Java** untuk melihat empat grafik, memfilter tabel berdasarkan ukuran data, atau mengunduh hasil dalam format CSV.

### Contoh pengujian

| Jumlah data | Tahun | Linear Search | Fibonacci Search |
| ---: | ---: | :--- | :--- |
| 100 | 2010 | Indeks 46 · 47 pemeriksaan | Indeks 46 · 5 pemeriksaan |
| 10.000 | 2020 | Indeks 8054 · 8.055 pemeriksaan | Indeks 8128 · 7 pemeriksaan |
| 10.000 | 2027 | Tidak ditemukan · 10.000 pemeriksaan | Tidak ditemukan · 19 pemeriksaan |

Indeks dimulai dari 0. Karena beberapa buku dapat terbit pada tahun yang sama, dua indeks berbeda bisa sama-sama benar. Tahun 2027 berada di luar rentang data dan digunakan untuk menguji pencarian yang gagal.

## Rancangan eksperimen

Program membangkitkan 10.000 tahun terbit dalam rentang 1990–2026 dengan `Random(42)`. Setiap ukuran uji mengambil elemen pertama dari deret yang sama, sebanyak 100, 1.000, 5.000, atau 10.000 elemen.

| Pengujian | Algoritma | Kondisi | Skenario |
| :--- | :--- | :--- | ---: |
| Pengurutan | Quick Sort dan Bubble Sort | Acak, menaik, menurun | 24 |
| Pencarian | Linear Search dan Fibonacci Search | Target awal, tengah, akhir, tidak ditemukan | 32 |

Tab **Hasil Java** memuat 56 skenario utama dari Tabel 4.1 dan 4.2 laporan. Grafik pengurutan menggunakan data acak. Grafik pencarian merangkum rata-rata empat kondisi target untuk setiap ukuran. Empat uji tambahan di Bab V dihitung terpisah.

### Membaca waktu eksekusi

| Sumber | Satuan | Ulangan pengurutan | Ulangan pencarian |
| :--- | :--- | ---: | ---: |
| Simulasi di browser · JavaScript | Milidetik (ms) | 5 | 10.000 |
| Hasil Java · OpenJDK 27.0.1.1 | Nanodetik (ns) | 10 | 10.000 |

Gunakan **Hasil Java** saat membahas angka laporan. Java mengukur durasi setelah pemanasan dengan `System.nanoTime()`. Simulasi mengukur durasi langsung di perangkat pengguna dengan `performance.now()`. Perbedaan lingkungan eksekusi dan resolusi pengukur waktu dapat memengaruhi hasil.

## Menjalankan proyek secara lokal

### Aplikasi web

Pilih **Code → Download ZIP** di GitHub. Ekstrak seluruh isi ZIP, lalu buka [index.html](index.html) di browser. Biarkan `index.html`, [pustaka.js](pustaka.js), dan `Pustaka-IntelliJ.zip` dalam folder yang sama. Simulasi dapat berjalan tanpa server atau koneksi internet.

### Program Java

1. Klik **Proyek IntelliJ (.zip)** di website dan ekstrak ZIP. Jika sudah mengunduh seluruh repositori, gunakan folder [source code](source%20code/) di dalamnya.
2. Di IntelliJ IDEA, pilih **File → Open** dan buka folder `source code` yang berisi `.idea`, `source code.iml`, dan `src`. Pilih JDK 27 jika diminta.
3. Buka [src/DataGenerator.java](source%20code/src/DataGenerator.java) dan klik segitiga hijau di samping metode `main`.

Untuk menjalankan program lewat terminal, buka folder `source code/src` dan gunakan perintah berikut.

```sh
javac -encoding UTF-8 DataGenerator.java
java DataGenerator
```

Setelah semua skenario selesai, masukkan tahun seperti `2020` dan tekan **Enter** untuk membandingkan hasil kedua algoritma pencarian.
