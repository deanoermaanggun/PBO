# PERTEMUAN 6 – Encapsulation dan Constructor

## Deskripsi
Program Sistem Pengelolaan Data Hewan di Pet Hotel merupakan program Java yang digunakan untuk mengelola data pemilik, data hewan, serta menghitung biaya penitipan hewan.

Pada praktikum pertemuan 6, program dikembangkan dengan menerapkan konsep **Encapsulation** dan **Constructor**. Selain itu, terdapat penambahan fitur pilihan kamar VIP dan Reguler untuk memberikan pilihan layanan penitipan kepada pengguna.

## Materi yang Dipelajari

### 1. Encapsulation
Encapsulation merupakan konsep OOP yang digunakan untuk melindungi atribut dalam sebuah class dengan menggunakan access modifier `private`.

Pengaksesan dan perubahan data dilakukan melalui method:
- Setter untuk mengubah atau mengisi nilai atribut.
- Getter untuk mengambil atau membaca nilai atribut.

### 2. Constructor
Constructor merupakan method khusus yang digunakan untuk menginisialisasi objek ketika objek dibuat.

Pada program ini, constructor diterapkan pada class:
- DataPemilik
- DataHewan
- HitungBiaya

## Struktur Program

| Nama Class | Fungsi |
|---|---|
| DataPemilik | Mengelola data pemilik hewan |
| DataHewan | Mengelola data hewan |
| HitungBiaya | Menghitung biaya penitipan |
| PET_HOTEL | Menjalankan program utama |

## Implementasi dalam Project

Konsep Encapsulation dan Constructor diterapkan dalam pengembangan program Sistem Pengelolaan Data Hewan di Pet Hotel.

Implementasi yang dilakukan meliputi:

1. **Pengelolaan Data Pemilik**  
   Program dapat menerima dan menyimpan data pemilik hewan berupa nama pemilik, nomor HP, dan alamat. Atribut dibuat private dan diakses melalui method setter dan getter.

2. **Pengelolaan Data Hewan**  
   Program dapat menerima data hewan berupa nama hewan, jenis hewan, dan umur hewan. Data tersebut dikelola menggunakan konsep Encapsulation.

3. **Constructor pada Class**  
   Constructor digunakan untuk menginisialisasi objek DataPemilik, DataHewan, dan HitungBiaya agar atribut dapat langsung diberikan nilai ketika objek dibuat.

4. **Penambahan Fitur Kamar VIP dan Reguler**  
   Pada pertemuan ini ditambahkan pilihan jenis kamar penitipan, yaitu:
   - Kamar VIP dengan biaya Rp100.000 per hari.
   - Kamar Reguler dengan biaya Rp50.000 per hari.

5. **Perhitungan Biaya Penitipan**  
   Program menghitung total biaya berdasarkan jenis kamar dan lama penitipan. Selain itu, terdapat potongan diskon sebesar 10% untuk penitipan minimal 7 hari.

## Keterangan
Pada praktikum pertemuan ini, program Sistem Pengelolaan Data Hewan di Pet Hotel dikembangkan dengan menerapkan konsep Encapsulation dan Constructor. Program terdiri dari empat class yang memiliki fungsi masing-masing, yaitu DataPemilik, DataHewan, HitungBiaya, dan PET_HOTEL.

Selain penerapan kedua konsep OOP tersebut, program juga dilengkapi dengan fitur pilihan kamar VIP dan Reguler, perhitungan biaya berdasarkan lama penitipan, serta pemberian diskon sebesar 10% untuk penitipan minimal 7 hari.