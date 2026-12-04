# PERTEMUAN 3 – Control Statement

## Deskripsi
Pada pertemuan ketiga mata kuliah Pemrograman Berorientasi Objek (PBO), materi yang dipelajari adalah **Control Statement** atau pernyataan kontrol dalam bahasa pemrograman Java.

Control Statement digunakan untuk mengatur alur jalannya program berdasarkan kondisi tertentu. Pada praktikum ini, konsep tersebut diterapkan melalui beberapa program sederhana yang menggunakan percabangan untuk membandingkan bilangan, menentukan jenis bilangan, dan memilih nama hari berdasarkan angka yang dimasukkan oleh pengguna.

## Materi yang Dipelajari
- Pengertian Control Statement.
- Penggunaan percabangan `if`.
- Penggunaan percabangan `if-else`.
- Penggunaan percabangan `if-else if-else`.
- Penggunaan operator perbandingan.
- Penggunaan operator modulus (`%`) untuk menentukan bilangan ganjil dan genap.
- Penggunaan kondisi untuk mengatur alur program.
- Input menggunakan `Scanner` dan output menggunakan `System.out.println()`.

## Praktikum dan Hasil Quiz

Pada pertemuan ini terdapat empat program latihan yang dibuat untuk memahami penggunaan kondisi dan alur kontrol dalam Java.

### 1. Bilangan Terbesar
Membuat program untuk membandingkan dua bilangan yang dimasukkan oleh pengguna dan menentukan hubungan antara kedua bilangan tersebut.

- Input: Dua bilangan (`a` dan `b`).
- Control Statement: `if`, `else if`, dan `else`.
- Kondisi:
  - Jika `a < b`, maka bilangan pertama lebih kecil.
  - Jika `a > b`, maka bilangan pertama lebih besar.
  - Jika keduanya tidak memenuhi kondisi sebelumnya, maka kedua bilangan sama.

### 2. Diskon
Membuat program untuk menghitung diskon pembelian sebesar 20% dari harga yang dimasukkan oleh pengguna.

- Input: Jumlah pembelian.
- Diskon: 20% dari harga pembelian.
- Perhitungan: Harga pembelian dikurangi jumlah diskon.
- Output: Harga pembelian, jumlah diskon, dan total pembayaran.

Program ini menggunakan variabel dan operasi matematika untuk melakukan perhitungan secara berurutan.

### 3. Ganjil Genap
Membuat program untuk menentukan apakah suatu bilangan termasuk bilangan ganjil atau genap.

- Input: Satu bilangan (`nilai`).
- Control Statement: `if` dan `else`.
- Kondisi: Menggunakan operator modulus (`%`) untuk memeriksa sisa hasil pembagian dengan 2.
  - Jika `nilai % 2 == 0`, maka bilangan termasuk genap.
  - Jika tidak, maka bilangan termasuk ganjil.

### 4. Nama Hari
Membuat program untuk menampilkan nama hari berdasarkan angka yang dimasukkan oleh pengguna.

- Input: Angka 0 sampai 6.
- Control Statement: `if`, `else if`, dan `else`.
- Ketentuan:
  - 0 = Minggu
  - 1 = Senin
  - 2 = Selasa
  - 3 = Rabu
  - 4 = Kamis
  - 5 = Jumat
  - 6 = Sabtu
- Jika angka yang dimasukkan tidak sesuai dengan pilihan, program akan menampilkan pesan "Pilihan Tidak Valid".

## Implementasi dalam Program

Beberapa konsep Control Statement yang diterapkan dalam program praktikum ini antara lain:

1. **If**  
   Digunakan untuk memeriksa suatu kondisi sebelum menjalankan perintah tertentu. Contohnya pada program `GanjilGenap` untuk memeriksa apakah suatu bilangan habis dibagi 2.

2. **If-Else**  
   Digunakan untuk menentukan satu dari dua kemungkinan berdasarkan kondisi yang diperiksa. Contohnya pada program `GanjilGenap`, yaitu menentukan bilangan termasuk ganjil atau genap.

3. **If-Else If-Else**  
   Digunakan untuk memeriksa beberapa kondisi secara berurutan. Contohnya pada program `BilanganTerbesar` untuk membandingkan dua bilangan dan `NamaHari` untuk menentukan nama hari berdasarkan angka.

4. **Operator Perbandingan**  
   Digunakan untuk membandingkan nilai, seperti operator `<`, `>`, dan `==` dalam menentukan kondisi program.

5. **Operator Modulus (`%`)**  
   Digunakan untuk memperoleh sisa hasil pembagian. Pada program `GanjilGenap`, operator ini digunakan untuk menentukan jenis bilangan.

6. **Input dan Output**  
   Menggunakan `Scanner` untuk menerima masukan dari pengguna dan `System.out.println()` untuk menampilkan hasil berdasarkan kondisi yang dijalankan.

