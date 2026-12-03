import java.util.Scanner;

/*
 * PROJECT UTS ALGORITMA PEMROGRAMAN - TEKNIK ELEKTRO
 * Judul : Program Sistem Penarikan Uang (Simulasi ATM) Berbasis Menu
 * Nama  : [ISI NAMA]
 * NIM   : [ISI NIM]
 * Bahasa: Java (JDK 11 ke atas)
 *
 * LATAR BELAKANG STUDI KASUS
 * ATM adalah sistem tertanam (embedded system) yang menggabungkan perangkat
 * elektronik (keypad, layar, modul pengeluaran uang) dengan logika kontrol
 * perangkat lunak. Logika inti ATM: memverifikasi PIN, memeriksa saldo dan
 * batas penarikan, menghitung potongan saldo + biaya admin, lalu menentukan
 * rincian pecahan uang yang dikeluarkan. Kesalahan logika pada tahap ini dapat
 * membuat saldo tidak akurat atau uang keluar tanpa validasi. Program ini
 * mensimulasikan logika tersebut dalam aplikasi console.
 *
 * Kompilasi  : javac ATM.java
 * Menjalankan: java ATM        (atau langsung: java ATM.java)
 * PIN demo   : 1234
 */
public class ATM {

    // ===================== KONSTANTA SISTEM =====================
    static final long SALDO_AWAL         = 2000000;  // saldo awal rekening (Rp)
    static final int  PIN_BENAR          = 1234;     // PIN demo
    static final int  MAKS_PERCOBAAN_PIN = 3;        // kesempatan memasukkan PIN
    static final long KELIPATAN          = 50000;    // nominal harus kelipatan ini
    static final long MAKS_PER_TRANSAKSI = 1000000;  // batas sekali tarik
    static final long MAKS_HARIAN        = 1500000;  // batas total tarik per hari
    static final long SALDO_MINIMAL      = 50000;    // saldo yang wajib mengendap
    static final long BIAYA_ADMIN        = 2500;     // biaya admin per penarikan
    static final int  MAKS_RIWAYAT       = 10;       // jumlah riwayat yang disimpan
    static final long[] PECAHAN          = {100000, 50000}; // pecahan uang kertas

    // ===================== DATA REKENING (STATE) =====================
    static long saldo = SALDO_AWAL;
    static long totalHarian = 0;
    static long[] riwayat = new long[MAKS_RIWAYAT];
    static int jumlahRiwayat = 0;

    static Scanner input = new Scanner(System.in);

    // ===================== FUNGSI BANTU =====================

    // Mengubah angka menjadi teks dengan pemisah ribuan: 1500000 -> "Rp 1.500.000"
    static String formatRupiah(long nilai) {
        String s = Long.toString(nilai);
        String hasil = "";
        int hitung = 0;
        for (int i = s.length() - 1; i >= 0; i--) {   // perulangan dari digit terakhir
            hasil = s.charAt(i) + hasil;
            hitung++;
            if (hitung % 3 == 0 && i != 0) hasil = "." + hasil;
        }
        return "Rp " + hasil;
    }

    // Membaca satu bilangan bulat. Mengembalikan null bila bukan angka / kosong / terlalu panjang.
    static Long bacaBilangan(String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {                   // input berakhir -> keluar dengan aman
            System.out.println("\nInput berakhir. Program ditutup.");
            System.exit(0);
        }
        String s = input.nextLine().trim();
        int awal = 0;
        boolean negatif = false;
        if (!s.isEmpty() && s.charAt(0) == '-') { negatif = true; awal = 1; }
        if (s.length() - awal < 1 || s.length() - awal > 12) return null;
        long nilai = 0;
        for (int i = awal; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return null;       // ada karakter bukan angka
            nilai = nilai * 10 + (c - '0');
        }
        return negatif ? -nilai : nilai;
    }

    static void tungguEnter() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        if (input.hasNextLine()) input.nextLine();
        System.out.println();
    }

    static void tampilMenu() {
        System.out.println("\n====================================");
        System.out.println("     SISTEM PENARIKAN UANG (ATM)");
        System.out.println("====================================");
        System.out.println("1. Cek saldo");
        System.out.println("2. Tarik tunai");
        System.out.println("3. Riwayat dan analisis penarikan");
        System.out.println("4. Informasi program");
        System.out.println("5. Keluar");
    }

    // ===================== PROSES UTAMA =====================

    // Menu 1: menampilkan saldo
    static void cekSaldo() {
        System.out.println("\n--- CEK SALDO ---");
        System.out.println("Saldo saat ini        : " + formatRupiah(saldo));
        System.out.println("Total tarik hari ini  : " + formatRupiah(totalHarian));
        System.out.println("Sisa limit harian     : " + formatRupiah(MAKS_HARIAN - totalHarian));
    }

    // Menyimpan nominal ke riwayat (geser data lama bila penuh)
    static void simpanRiwayat(long nominal) {
        if (jumlahRiwayat == MAKS_RIWAYAT) {
            for (int i = 1; i < MAKS_RIWAYAT; i++) riwayat[i - 1] = riwayat[i];
            jumlahRiwayat--;
        }
        riwayat[jumlahRiwayat] = nominal;
        jumlahRiwayat++;
    }

    // Menu 2: proses penarikan tunai lengkap dengan validasi
    static void tarikTunai() {
        long nominal = 0;

        System.out.println("\n--- TARIK TUNAI ---");
        System.out.println("1. Rp 100.000");
        System.out.println("2. Rp 500.000");
        System.out.println("3. Rp 1.000.000");
        System.out.println("4. Nominal lain");
        System.out.println("0. Batal");
        Long pilihan = bacaBilangan("Pilih nominal: ");
        if (pilihan == null) {
            System.out.println("[ERROR] Pilihan harus berupa angka bulat!");
            return;
        }

        int pil = (pilihan >= 0 && pilihan <= 4) ? pilihan.intValue() : -1;  // -1 = di luar opsi
        switch (pil) {                                 // percabangan switch-case
            case 1: nominal = 100000;  break;
            case 2: nominal = 500000;  break;
            case 3: nominal = 1000000; break;
            case 4:
                Long n = bacaBilangan("Masukkan nominal (Rp): ");
                if (n == null) {
                    System.out.println("[ERROR] Nominal harus berupa angka bulat tanpa titik/huruf!");
                    return;
                }
                nominal = n;
                break;
            case 0:
                System.out.println("Penarikan dibatalkan.");
                return;
            default:
                System.out.println("[ERROR] Pilihan nominal tidak tersedia (0-4)!");
                return;
        }

        // ---- Validasi nominal ----
        if (nominal < 0) {
            System.out.println("[ERROR] Nominal tidak boleh negatif!");
            return;
        }
        if (nominal == 0) {
            System.out.println("[ERROR] Nominal harus lebih dari nol!");
            return;
        }
        if (nominal % KELIPATAN != 0) {
            System.out.println("[ERROR] Nominal harus kelipatan " + formatRupiah(KELIPATAN) + "!");
            return;
        }
        if (nominal > MAKS_PER_TRANSAKSI) {
            System.out.println("[ERROR] Melebihi batas per transaksi (" + formatRupiah(MAKS_PER_TRANSAKSI) + ")!");
            return;
        }

        long totalPotong = nominal + BIAYA_ADMIN;
        if (saldo - totalPotong < SALDO_MINIMAL) {
            System.out.println("[ERROR] Saldo tidak cukup! Saldo harus tersisa minimal "
                    + formatRupiah(SALDO_MINIMAL) + " setelah penarikan.");
            System.out.println("        Dana dibutuhkan: " + formatRupiah(totalPotong)
                    + " (termasuk biaya admin).");
            return;
        }
        if (totalHarian + nominal > MAKS_HARIAN) {
            System.out.println("[ERROR] Melebihi batas penarikan harian (" + formatRupiah(MAKS_HARIAN) + ")!");
            System.out.println("        Sisa limit hari ini: " + formatRupiah(MAKS_HARIAN - totalHarian));
            return;
        }

        // ---- Proses penarikan berhasil ----
        saldo -= totalPotong;
        totalHarian += nominal;
        simpanRiwayat(nominal);

        String kategori;                               // klasifikasi nominal
        if (nominal <= 300000)      kategori = "Kecil";
        else if (nominal <= 700000) kategori = "Sedang";
        else                        kategori = "Besar";

        System.out.println("\n[BERHASIL] Penarikan tunai diproses.");
        System.out.println("Nominal ditarik : " + formatRupiah(nominal));
        System.out.println("Biaya admin     : " + formatRupiah(BIAYA_ADMIN));
        System.out.println("Sisa saldo      : " + formatRupiah(saldo));
        System.out.println("Kategori        : Penarikan " + kategori);

        // Rincian pecahan uang (greedy) memakai perulangan for
        System.out.println("Rincian uang    :");
        long sisa = nominal;
        for (int i = 0; i < PECAHAN.length; i++) {
            long lembar = sisa / PECAHAN[i];
            sisa = sisa % PECAHAN[i];
            if (lembar > 0)
                System.out.println("   " + lembar + " lembar x " + formatRupiah(PECAHAN[i]));
        }

        if (saldo < 500000)
            System.out.println("Peringatan      : Saldo Anda menipis, pertimbangkan untuk menabung.");
    }

    // Menu 3: menampilkan riwayat dan analisis sederhana
    static void riwayatDanAnalisis() {
        System.out.println("\n--- RIWAYAT DAN ANALISIS PENARIKAN ---");
        if (jumlahRiwayat == 0) {
            System.out.println("Belum ada penarikan pada sesi ini.");
            return;
        }

        long total = 0, terbesar = riwayat[0], terkecil = riwayat[0];
        int kecil = 0, sedang = 0, besar = 0;

        for (int i = 0; i < jumlahRiwayat; i++) {      // perulangan menelusuri riwayat
            System.out.println((i + 1) + ". " + formatRupiah(riwayat[i]));
            total += riwayat[i];
            if (riwayat[i] > terbesar) terbesar = riwayat[i];
            if (riwayat[i] < terkecil) terkecil = riwayat[i];
            if (riwayat[i] <= 300000)      kecil++;
            else if (riwayat[i] <= 700000) sedang++;
            else                           besar++;
        }

        double rata = (double) total / jumlahRiwayat;
        System.out.println("\nJumlah transaksi : " + jumlahRiwayat + " kali");
        System.out.println("Total ditarik    : " + formatRupiah(total));
        System.out.println("Rata-rata        : " + formatRupiah(Math.round(rata)));
        System.out.println("Terbesar         : " + formatRupiah(terbesar));
        System.out.println("Terkecil         : " + formatRupiah(terkecil));
        System.out.println("Kategori         : Kecil=" + kecil + ", Sedang=" + sedang + ", Besar=" + besar);
        System.out.println("Sisa limit harian: " + formatRupiah(MAKS_HARIAN - totalHarian));

        if (totalHarian >= MAKS_HARIAN)
            System.out.println("Rekomendasi      : Limit harian habis, lanjutkan besok.");
        else if (totalHarian * 100 >= MAKS_HARIAN * 80)
            System.out.println("Rekomendasi      : Penarikan hampir mencapai limit harian.");
        else
            System.out.println("Rekomendasi      : Penarikan masih dalam batas wajar.");
    }

    // Menu 4: informasi program dan aturan
    static void infoProgram() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Program  : Simulasi Sistem Penarikan Uang (ATM)");
        System.out.println("Pembuat  : [ISI NAMA] / [ISI NIM]");
        System.out.println("Aturan penarikan:");
        System.out.println(" - Nominal kelipatan " + formatRupiah(KELIPATAN));
        System.out.println(" - Maksimal per transaksi : " + formatRupiah(MAKS_PER_TRANSAKSI));
        System.out.println(" - Maksimal per hari      : " + formatRupiah(MAKS_HARIAN));
        System.out.println(" - Saldo mengendap minimal: " + formatRupiah(SALDO_MINIMAL));
        System.out.println(" - Biaya admin            : " + formatRupiah(BIAYA_ADMIN) + " per penarikan");
    }

    // ===================== PROGRAM UTAMA =====================
    public static void main(String[] args) {

        // ---- Autentikasi PIN (maksimal 3 kali) ----
        System.out.println("====================================");
        System.out.println("      SELAMAT DATANG DI ATM DEMO");
        System.out.println("====================================");
        boolean lolos = false;
        for (int percobaan = 1; percobaan <= MAKS_PERCOBAAN_PIN; percobaan++) {
            Long pin = bacaBilangan("Masukkan PIN: ");
            if (pin != null && pin == PIN_BENAR) {
                lolos = true;
                break;
            }
            System.out.println("[ERROR] PIN salah! Sisa kesempatan: " + (MAKS_PERCOBAAN_PIN - percobaan));
        }
        if (!lolos) {
            System.out.println("Kartu diblokir sementara. Hubungi bank terdekat.");
            return;
        }

        // ---- Perulangan menu utama ----
        long pilihan = 0;
        do {
            tampilMenu();
            Long p = bacaBilangan("Pilih menu: ");
            if (p == null) {
                System.out.println("[ERROR] Pilihan menu harus berupa angka!");
                pilihan = 0;                           // paksa ulang menu
                tungguEnter();
                continue;
            }
            pilihan = p;

            if (pilihan == 1) {
                cekSaldo();
            } else if (pilihan == 2) {
                tarikTunai();
            } else if (pilihan == 3) {
                riwayatDanAnalisis();
            } else if (pilihan == 4) {
                infoProgram();
            } else if (pilihan == 5) {
                System.out.println("\nTerima kasih telah menggunakan layanan ATM. Sampai jumpa!");
                break;
            } else {
                System.out.println("[ERROR] Menu tidak tersedia! Pilih angka 1-5.");
            }
            tungguEnter();
        } while (pilihan != 5);
    }
}
