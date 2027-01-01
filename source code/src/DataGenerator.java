import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class DataGenerator {

    static final int MIN = 1990, MAX = 2026;
    static final int ULANG_SORT = 10, ULANG_CARI = 10000;
    static long banding;

    // ==================== DATA GENERATOR ====================

    static int[] buatData() {
        Random rand = new Random(42);
        int[] data = new int[10000];

        for (int i = 0; i < data.length; i++) {
            data[i] = MIN + rand.nextInt(MAX - MIN + 1);
        }

        return data;
    }

    // ==================== PERTUKARAN DATA ====================

    static void tukar(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    // ==================== QUICK SORT ====================

    static void quickSort(int[] a, int kiri, int kanan) {

        if (kiri >= kanan) return;

        tukar(a, kiri, kiri + (kanan - kiri) / 2);

        int pivot = a[kiri];
        int lt = kiri;
        int i = kiri + 1;
        int gt = kanan;

        while (i <= gt) {
            banding++;

            int cmp = Integer.compare(a[i], pivot);

            if (cmp < 0) {
                tukar(a, lt++, i++);
            } else if (cmp > 0) {
                tukar(a, i, gt--);
            } else {
                i++;
            }
        }

        quickSort(a, kiri, lt - 1);
        quickSort(a, gt + 1, kanan);
    }

    // ==================== BUBBLE SORT ====================

    static void bubbleSort(int[] a) {

        for (int akhir = a.length - 1; akhir > 0; akhir--) {

            boolean berubah = false;

            for (int i = 0; i < akhir; i++) {
                banding++;

                if (a[i] > a[i + 1]) {
                    tukar(a, i, i + 1);
                    berubah = true;
                }
            }

            if (!berubah) break;
        }
    }

    // ==================== LINEAR SEARCH ====================

    static int linearSearch(int[] a, int target) {

        for (int i = 0; i < a.length; i++) {
            banding++;

            if (a[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // ==================== FIBONACCI SEARCH ====================

    static int fibonacciSearch(int[] a, int target) {

        int n = a.length;

        int f2 = 0;
        int f1 = 1;
        int f = 1;

        while (f < n) {
            f2 = f1;
            f1 = f;
            f = f1 + f2;
        }

        int offset = -1;

        while (f > 1) {

            int i = Math.min(offset + f2, n - 1);

            banding++;

            int cmp = Integer.compare(a[i], target);

            if (cmp < 0) {

                offset = i;

                f = f1;
                f1 = f2;
                f2 = f - f1;

            } else if (cmp > 0) {

                f = f2;
                f1 = f1 - f2;
                f2 = f - f1;

            } else {
                return i;
            }
        }

        if (f1 == 1 && offset + 1 < n) {
            banding++;

            if (a[offset + 1] == target) {
                return offset + 1;
            }
        }

        return -1;
    }

    // ==================== TAMPILAN DATA ====================

    static String cuplikan(int[] a) {

        return Arrays.toString(
                Arrays.copyOf(a, Math.min(20, a.length))
        );
    }

    // ==================== VALIDASI SORTING ====================

    static void cekUrutan(int[] awal, int[] hasil) {

        int[] jumlah = new int[MAX - MIN + 1];

        for (int x : awal) {
            jumlah[x - MIN]++;
        }

        for (int i = 0; i < hasil.length; i++) {

            if (i > 0 && hasil[i - 1] > hasil[i]) {
                throw new AssertionError("Urutan salah");
            }

            jumlah[hasil[i] - MIN]--;
        }

        for (int x : jumlah) {

            if (x != 0) {
                throw new AssertionError("Isi berubah");
            }
        }
    }

    // ==================== PENGUJIAN SORTING ====================

    static void ujiSort(int[] awal, String kondisi, boolean quick) {

        long total = 0;
        int[] a = null;

        int pemanasan = awal.length == 100 ? 500 : 3;

        for (int r = -pemanasan; r < ULANG_SORT; r++) {

            a = awal.clone();

            banding = 0;

            long mulai = System.nanoTime();

            if (quick) {
                quickSort(a, 0, a.length - 1);
            } else {
                bubbleSort(a);
            }

            long durasi = System.nanoTime() - mulai;

            if (r >= 0) {
                total += durasi;
            }

            cekUrutan(awal, a);
        }

        System.out.printf(
                "%s | %d | %s | %.2f ns | %d%n",
                quick ? "Quick Sort" : "Bubble Sort",
                a.length,
                kondisi,
                (double) total / ULANG_SORT,
                banding
        );

        System.out.println("Sesudah: " + cuplikan(a));
    }

    static void urutKeduanya(int[] awal, String kondisi) {

        System.out.println(
                "Sebelum " + kondisi + ": " + cuplikan(awal)
        );

        ujiSort(awal, kondisi, true);
        ujiSort(awal, kondisi, false);
    }

    // ==================== PENGUJIAN SEARCHING ====================

    static void ujiCari(int[] a, int target,
                        String posisi, boolean linear) {

        boolean ada = false;

        for (int x : a) {

            if (x == target) {
                ada = true;
                break;
            }
        }

        long total = 0;
        int indeks = -1;

        for (int r = -2000; r < ULANG_CARI; r++) {

            banding = 0;

            long mulai = System.nanoTime();

            indeks = linear
                    ? linearSearch(a, target)
                    : fibonacciSearch(a, target);

            long durasi = System.nanoTime() - mulai;

            if (r >= 0) {
                total += durasi;
            }

            if (indeks == -1 ? ada : a[indeks] != target) {
                throw new AssertionError(
                        "Hasil pencarian salah"
                );
            }
        }

        System.out.printf(
                "%s | %d | %s | %d | %s | %.2f ns | %d%n",
                linear ? "Linear Search" : "Fibonacci Search",
                a.length,
                posisi,
                target,
                indeks == -1
                        ? "Tidak ditemukan"
                        : "Indeks " + indeks,
                (double) total / ULANG_CARI,
                banding
        );
    }

    static void cariKeduanya(int[] a, int target, String posisi) {

        ujiCari(a, target, posisi, true);
        ujiCari(a, target, posisi, false);
    }

    // ==================== PROGRAM UTAMA ====================

    public static void main(String[] args) {

        int[] data = buatData();

        int min = data[0];
        int max = data[0];

        for (int x : data) {

            if (x < min) min = x;
            if (x > max) max = x;
        }

        System.out.println(
                "Kelompok 2 | Perpustakaan | Tahun terbit"
        );

        System.out.println("Jumlah data: " + data.length);

        System.out.println(
                "20 data pertama: " + cuplikan(data)
        );

        System.out.println(
                "Minimum: " + min + " | Maksimum: " + max
        );

        int[] ukuran = {100, 1000, 5000, 10000};

        for (int n : ukuran) {

            // Menyiapkan data random

            int[] acak = Arrays.copyOf(data, n);

            // Menyiapkan data ascending

            int[] naik = acak.clone();

            quickSort(naik, 0, n - 1);

            cekUrutan(acak, naik);

            // Menyiapkan data descending

            int[] turun = new int[n];

            for (int i = 0; i < n; i++) {
                turun[i] = naik[n - 1 - i];
            }

            // Pengujian sorting

            System.out.println(
                    "\nAlgoritma | n | Kondisi | Rata-rata | Perbandingan"
            );

            urutKeduanya(acak, "Random");

            urutKeduanya(naik, "Ascending");

            urutKeduanya(turun, "Descending");

            // Pengujian searching

            System.out.println(
                    "\nAlgoritma | n | Posisi | Target | Hasil | Rata-rata | Perbandingan"
            );

            cariKeduanya(naik, naik[0], "Awal");

            cariKeduanya(naik, naik[n / 2], "Tengah");

            cariKeduanya(naik, naik[n - 1], "Akhir");

            cariKeduanya(naik, MAX + 1, "Tidak ada");
        }

        // Pencarian manual berdasarkan input pengguna

        quickSort(data, 0, data.length - 1);

        Scanner input = new Scanner(System.in);

        System.out.println(
                "\nMasukkan tahun terbit untuk 10000 data:"
        );

        if (input.hasNextInt()) {

            cariKeduanya(data, input.nextInt(), "Manual");

        } else {

            System.out.println("Masukkan bilangan bulat.");
        }
    }
}
