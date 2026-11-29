# PERTEMUAN 2 – Data Type, Variable, Method, and Expression

## Deskripsi
Pada pertemuan kedua mata kuliah Pemrograman Berorientasi Objek (PBO), materi yang dipelajari adalah penggunaan tipe data, variabel, method, dan ekspresi dalam bahasa pemrograman Java.

## Materi yang Dipelajari
- **Data Type (Tipe Data):** Mengenal tipe data `int` dan `double` untuk menyimpan nilai dalam program.
- **Variable (Variabel):** Menggunakan variabel untuk menyimpan data yang dimasukkan oleh pengguna maupun hasil perhitungan.
- **Method:** Membuat method untuk memisahkan proses perhitungan dari method utama `main()`.
- **Expression (Ekspresi):** Menggunakan operator matematika seperti penjumlahan, perkalian, dan pembagian untuk melakukan perhitungan.
- **Input dan Output:** Menggunakan `Scanner` untuk menerima input dan `System.out.println()` untuk menampilkan hasil.
- **Class Math:** Menggunakan `Math.PI` dan `Math.ceil()` untuk membantu proses perhitungan matematika.

## Praktikum dan Hasil Quiz

Pada pertemuan ini terdapat tiga program perhitungan matematika sederhana yang dibuat menggunakan Java.

### 1. Luas Kubus
Membuat program untuk menghitung luas permukaan kubus berdasarkan nilai panjang sisi yang dimasukkan oleh pengguna.

- Input: Panjang sisi kubus.
- Method: `luaskubus(int sisi)`
- Tipe Data: `int`
- Penggunaan: `Scanner` untuk input dan `Math.ceil()` untuk pembulatan hasil.

### 2. Luas Tabung
Membuat program untuk menghitung luas permukaan tabung berdasarkan jari-jari dan tinggi yang dimasukkan oleh pengguna.

- Input: Jari-jari (`r`) dan tinggi (`t`).
- Method: `hitungluas(int r, int t)`
- Tipe Data: `int` dan `double`
- Rumus: 2 × π × r × (r + t)
- Penggunaan: `Math.PI` untuk nilai π dan `Math.ceil()` untuk pembulatan hasil.

### 3. Luas Trapesium
Membuat program untuk menghitung luas trapesium berdasarkan sisi atas, sisi bawah, dan tinggi yang dimasukkan oleh pengguna.

- Input: Sisi atas (`a`), sisi bawah (`b`), dan tinggi (`t`).
- Method: `hitungluas(int a, int b, int t)`
- Tipe Data: `int` dan `double`
- Rumus: ½ × (a + b) × t
- Penggunaan: `Math.ceil()` untuk pembulatan hasil perhitungan.

## Implementasi dalam Program

Beberapa konsep yang diterapkan dalam ketiga program tersebut antara lain:

1. **Tipe Data (`int` dan `double`)**  
   Tipe data `int` digunakan untuk menyimpan nilai input seperti sisi, jari-jari, dan tinggi. Sementara itu, tipe data `double` digunakan untuk menyimpan hasil perhitungan yang dapat memiliki nilai desimal.

2. **Variabel**  
   Variabel seperti `sisi`, `r`, `t`, `a`, dan `b` digunakan untuk menyimpan nilai yang dimasukkan oleh pengguna. Variabel `luas` digunakan untuk menyimpan hasil perhitungan.

3. **Method**  
   Method `luaskubus()`, `hitungluas()` pada tabung, dan `hitungluas()` pada trapesium digunakan untuk memisahkan proses perhitungan dari method `main()`.

4. **Ekspresi Matematika**  
   Setiap program menggunakan operator matematika untuk melakukan perhitungan sesuai rumus bangun ruang atau bangun datar yang dibuat.

5. **Scanner**  
   Class `Scanner` digunakan untuk menerima input dari pengguna melalui keyboard menggunakan method `nextInt()`.

6. **Class Math**  
   `Math.PI` digunakan untuk memperoleh nilai π pada perhitungan luas tabung, sedangkan `Math.ceil()` digunakan untuk membulatkan hasil perhitungan ke atas.
