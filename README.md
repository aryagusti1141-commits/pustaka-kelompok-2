# Pustaka | Kelompok 2, Kelas E

Simulasi pengurutan dan pencarian tahun terbit buku untuk tugas besar Algoritma dan Pemrograman.

## Cara menjalankan

Buka `index.html` di browser modern. Jika memakai ZIP, ekstrak seluruh isinya lebih dulu dan biarkan ketiga file program dalam satu folder. Tidak perlu server, akses internet, atau instalasi untuk membuka simulasi.

- **Simulasi** menjalankan Quick Sort tiga arah, Bubble Sort, Linear Search dan Fibonacci Search di JavaScript. Pilih jumlah data, urutan awal dan tahun, lalu klik **Jalankan simulasi**. Pencarian selalu memakai salinan terurut menaik.
- **Hasil Java** menyajikan empat grafik dan 56 pengukuran dari Tabel 4.1 dan 4.2 laporan. Gunakan pilihan ukuran untuk menyaring tabel dan mengunduh CSV. Angka pada grafik pencarian merupakan rata-rata empat target per algoritma dan ukuran.
- **Kode Java** mengunduh `DataGenerator.java` asli.

## Demo singkat

1. Pilih 100 data acak dan cari 2010. Pengurutan memerlukan 435 dan 4.884 perbandingan. Kedua pencarian menemukan indeks 46, masing-masing dalam 47 dan 5 pemeriksaan.
2. Pilih 10.000 data dan cari 2027. Kedua algoritma melaporkan bahwa tahun tersebut tidak ditemukan.
3. Cari 2020 pada 10.000 data. Indeks 8054 dan 8128 sama-sama sah karena tahun berulang. Indeks pertama adalah 0.

## Program Java

Buka `DataGenerator.java` dalam proyek Java di IntelliJ IDEA dan jalankan main. Alternatif dengan JDK 27 dari terminal di folder ini:

```sh
javac -encoding UTF-8 DataGenerator.java
java DataGenerator
```

Ketik tahun saat diminta. Program menghasilkan 10.000 tahun pada rentang 1990–2026 dengan Random(42). Laporan menggunakan OpenJDK 27.0.1.1, 10 ulangan pengurutan dan 10.000 ulangan pencarian setelah pemanasan. Waktu dinyatakan dalam nanodetik.

## Perbedaan pengukuran

Simulasi menggunakan performance.now() dalam milidetik dengan 5 pengulangan pengurutan dan 10.000 pengulangan pencarian. Resolusi timer, pemanasan, mesin JavaScript dan perangkat memengaruhi durasi. Gunakan angka OpenJDK pada tab Hasil Java untuk pembahasan laporan. Empat uji tambahan pada Bab V berada di luar 56 skenario utama.

## Struktur

- `index.html` memuat tampilan, interaksi, tabel, grafik dan ekspor CSV.
- `pustaka.js` memuat generator yang mengikuti java.util.Random, empat algoritma, pengukuran dan data hasil Java.
- `DataGenerator.java` berisi implementasi asli untuk IntelliJ.
