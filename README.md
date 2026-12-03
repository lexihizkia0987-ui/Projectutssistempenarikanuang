# Projectutssistempenarikanuang
sistem penarikan uang
Latar Belakang
Anjungan Tunai Mandiri atau ATM merupakan layanan perbankan elektronik yang memudahkan nasabah melakukan transaksi secara mandiri, salah satunya penarikan uang tunai. Dalam proses penarikan, sistem harus memastikan bahwa pengguna memasukkan PIN yang benar, nominal penarikan sesuai ketentuan, dan saldo rekening mencukupi. Sistem juga perlu memperhatikan batas penarikan per transaksi, batas penarikan harian, saldo minimum yang harus tersisa, serta biaya administrasi. Pemeriksaan tersebut diperlukan agar transaksi berjalan secara teratur dan pencatatan saldo tetap sesuai.
Pada tugas ini dibuat program simulasi sistem penarikan uang ATM menggunakan bahasa pemrograman Java. Program dijalankan melalui console dan menyediakan beberapa menu, yaitu cek saldo, tarik tunai, riwayat dan analisis penarikan, informasi program, serta keluar. Sebelum menu utama ditampilkan, pengguna harus melewati proses verifikasi PIN. Pengguna diberikan maksimal tiga kali kesempatan untuk memasukkan PIN. Jika seluruh percobaan gagal, akses dihentikan dan kartu disimulasikan terblokir sementara.
Pada menu penarikan tunai, program memeriksa nominal yang dimasukkan. Nominal harus lebih dari nol, tidak boleh negatif, harus merupakan kelipatan Rp50.000, dan tidak melebihi Rp1.000.000 untuk satu transaksi. Selain itu, saldo setelah dikurangi nominal penarikan dan biaya administrasi Rp2.500 harus tetap menyisakan minimal Rp50.000. Jumlah penarikan dalam satu hari juga dibatasi maksimal Rp1.500.000. Apabila seluruh ketentuan terpenuhi, saldo diperbarui, transaksi disimpan dalam riwayat, dan program menampilkan rincian pecahan uang.
Program ini juga menerapkan konsep dasar algoritma dan pemrograman, seperti input dan output, percabangan, perulangan, array, fungsi, serta pengolahan data. Riwayat transaksi digunakan untuk menghitung jumlah transaksi, total penarikan, rata-rata, nominal terbesar dan terkecil, serta pengelompokan transaksi menjadi kategori kecil, sedang, dan besar. Dengan simulasi ini, alur kerja sistem penarikan uang dapat dipahami melalui langkah algoritma dan digambarkan menggunakan flowchart.
2. Algoritma Program Sistem Penarikan Uang (ATM)
A. Algoritma Utama
1.	Mulai program.
2.	Tampilkan pesan selamat datang pada sistem ATM.
3.	Siapkan data awal, yaitu saldo Rp2.000.000, PIN demo 1234, total penarikan harian Rp0, dan riwayat transaksi yang masih kosong.
4.	Minta pengguna memasukkan PIN.
5.	Periksa apakah PIN yang dimasukkan benar.
6.	Jika PIN benar, lanjutkan ke menu utama.
7.	Jika PIN salah, kurangi kesempatan percobaan dan minta pengguna memasukkan PIN kembali.
8.	Jika PIN salah sebanyak tiga kali, tampilkan pesan bahwa kartu diblokir sementara, kemudian akhiri program.
9.	Tampilkan menu utama yang terdiri atas cek saldo, tarik tunai, riwayat dan analisis penarikan, informasi program, dan keluar.
10.	Minta pengguna memilih salah satu menu.
11.	Jika memilih menu 1, jalankan proses cek saldo.
12.	Jika memilih menu 2, jalankan proses penarikan tunai.
13.	Jika memilih menu 3, tampilkan riwayat dan analisis penarikan.
14.	Jika memilih menu 4, tampilkan informasi program dan aturan penarikan.
15.	Jika memilih menu 5, tampilkan pesan terima kasih dan akhiri program.
16.	Jika pilihan tidak sesuai, tampilkan pesan kesalahan.
17.	Untuk pilihan selain keluar, kembalikan proses ke menu utama.
18.	Selesai.
B. Algoritma Cek Saldo
19.	Mulai proses cek saldo.
20.	Tampilkan saldo rekening saat ini.
21.	Tampilkan total penarikan pada hari tersebut.
22.	Hitung dan tampilkan sisa limit penarikan harian, yaitu batas harian dikurangi total penarikan.
23.	Kembali ke menu utama.
C. Algoritma Penarikan Tunai
24.	Mulai proses penarikan tunai.
25.	Tampilkan pilihan nominal Rp100.000, Rp500.000, Rp1.000.000, nominal lain, atau batal.
26.	Minta pengguna memilih nominal penarikan.
27.	Jika pengguna memilih batal, tampilkan pesan pembatalan dan kembali ke menu utama.
28.	Jika memilih nominal lain, minta pengguna memasukkan nominal dalam bilangan bulat.
29.	Periksa apakah input berupa angka yang valid. Jika tidak valid, tampilkan pesan kesalahan dan batalkan proses penarikan.
30.	Periksa apakah nominal lebih dari nol dan bukan bilangan negatif.
31.	Periksa apakah nominal merupakan kelipatan Rp50.000.
32.	Periksa apakah nominal tidak melebihi batas Rp1.000.000 per transaksi.
33.	Hitung total dana yang dipotong dari saldo, yaitu nominal penarikan ditambah biaya administrasi Rp2.500.
34.	Periksa apakah saldo setelah pemotongan tetap minimal Rp50.000. Jika tidak, tampilkan pesan saldo tidak cukup.
35.	Periksa apakah total penarikan harian setelah transaksi tidak melebihi Rp1.500.000. Jika melebihi, tampilkan pesan bahwa batas harian terlampaui.
36.	Jika seluruh pemeriksaan berhasil, kurangi saldo dengan nominal penarikan dan biaya administrasi.
37.	Tambahkan nominal penarikan ke total penarikan harian.
38.	Simpan nominal transaksi ke dalam riwayat. Jika kapasitas riwayat penuh, hapus catatan paling lama dengan menggeser data.
39.	Tentukan kategori penarikan: kecil jika maksimal Rp300.000, sedang jika maksimal Rp700.000, dan besar jika lebih dari Rp700.000.
40.	Tampilkan nominal penarikan, biaya administrasi, sisa saldo, dan kategori penarikan.
41.	Hitung rincian lembar uang berdasarkan pecahan Rp100.000 dan Rp50.000, kemudian tampilkan hasilnya.
42.	Jika saldo kurang dari Rp500.000, tampilkan peringatan bahwa saldo mulai menipis.
43.	Kembali ke menu utama.
D. Algoritma Riwayat dan Analisis Penarikan
44.	Mulai proses riwayat dan analisis.
45.	Periksa apakah terdapat transaksi pada riwayat.
46.	Jika belum ada transaksi, tampilkan pesan bahwa belum ada penarikan dan kembali ke menu utama.
47.	Jika terdapat transaksi, siapkan variabel untuk menghitung total, rata-rata, nominal terbesar, nominal terkecil, dan jumlah setiap kategori.
48.	Telusuri seluruh data riwayat menggunakan perulangan.
49.	Tampilkan setiap nominal transaksi dan hitung total seluruh penarikan.
50.	Bandingkan setiap transaksi untuk memperoleh nominal terbesar dan terkecil.
51.	Kelompokkan transaksi ke kategori kecil, sedang, atau besar.
52.	Hitung rata-rata penarikan dengan membagi total penarikan dengan jumlah transaksi.
53.	Tampilkan jumlah transaksi, total, rata-rata, nominal terbesar dan terkecil, kategori transaksi, serta sisa limit harian.
54.	Tampilkan rekomendasi sesuai penggunaan limit harian.
55.	Kembali ke menu utama.
E. Algoritma Informasi Program
56.	Mulai proses informasi program.
57.	Tampilkan nama program simulasi sistem penarikan uang ATM.
58.	Tampilkan identitas pembuat program.
59.	Tampilkan aturan nominal kelipatan Rp50.000, batas per transaksi Rp1.000.000, batas harian Rp1.500.000, saldo minimal Rp50.000, dan biaya administrasi Rp2.500.
60.	Kembali ke menu utama.

<img width="930" height="817" alt="image" src="https://github.com/user-attachments/assets/bf75660a-e26c-42cc-9c2f-94343b025d8d" />
