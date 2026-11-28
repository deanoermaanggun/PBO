# PERTEMUAN 9 – Inheritance (Hierarchical Inheritance)

## Deskripsi
Program Sistem Pengelolaan Data Hewan di Pet Hotel merupakan program Java yang digunakan untuk mengelola data pemilik, data hewan, serta menghitung biaya penitipan hewan.

Pada praktikum pertemuan 9, program dikembangkan dengan menerapkan konsep Inheritance atau pewarisan, khususnya jenis Hierarchical Inheritance. Konsep ini diterapkan dengan membuat dua class turunan, yaitu KamarVIP dan KamarReguler, yang mewarisi class HitungBiaya.

## Materi yang Dipelajari

### 1. Inheritance
Inheritance merupakan konsep OOP yang memungkinkan sebuah class mewarisi atribut dan method dari class lain.

### 2. Hierarchical Inheritance
Hierarchical Inheritance merupakan jenis pewarisan ketika dua atau lebih subclass mewarisi satu superclass yang sama.

### 3. Keyword extends dan super
- `extends` digunakan untuk menghubungkan class anak dengan class induk.
- `super` digunakan untuk memanggil constructor atau anggota dari superclass.

## Struktur Program

| Nama Class | Fungsi |
|---|---|
| DataPemilik | Mengelola data pemilik hewan |
| DataHewan | Mengelola data hewan |
| HitungBiaya | Superclass untuk perhitungan biaya penitipan |
| KamarVIP | Subclass dengan tarif Rp100.000 per hari |
| KamarReguler | Subclass dengan tarif Rp50.000 per hari |
| PET_HOTEL | Class utama untuk menjalankan program |

## Implementasi dalam Project

Konsep Hierarchical Inheritance diterapkan pada sistem penitipan hewan di Pet Hotel dengan menggunakan class HitungBiaya sebagai superclass dan dua class turunan, yaitu KamarVIP dan KamarReguler.

Implementasi yang dilakukan meliputi:

1. **Superclass HitungBiaya**  
   Menyimpan atribut HargaPerHari serta menyediakan method untuk menghitung biaya penitipan, diskon, dan total biaya.

2. **Subclass KamarVIP**  
   Mewarisi class HitungBiaya menggunakan keyword `extends`. Constructor menggunakan `super(100000)` untuk menetapkan harga kamar VIP sebesar Rp100.000 per hari.

3. **Subclass KamarReguler**  
   Mewarisi class HitungBiaya menggunakan keyword `extends`. Constructor menggunakan `super(50000)` untuk menetapkan harga kamar Reguler sebesar Rp50.000 per hari.

4. **Penerapan Hierarchical Inheritance**  
   Kedua subclass, yaitu KamarVIP dan KamarReguler, memiliki satu superclass yang sama, yaitu HitungBiaya.

5. **Implementasi pada Class Main**  
   Pada menu perhitungan biaya, pengguna dapat memilih jenis kamar VIP atau Reguler. Program kemudian membuat objek dari class yang sesuai untuk menentukan harga penitipan.

6. **Perhitungan Biaya Penitipan**  
   Program menghitung total biaya berdasarkan harga kamar dan lama penitipan. Diskon sebesar 10% diberikan apabila lama penitipan minimal 7 hari.


## Keterangan
Pada praktikum pertemuan 9, program Sistem Pengelolaan Data Hewan di Pet Hotel dikembangkan dengan menerapkan konsep Hierarchical Inheritance. Penambahan class KamarVIP dan KamarReguler membuat program dapat mengelola dua jenis layanan penitipan dengan harga yang berbeda.

Melalui penerapan inheritance, kedua class turunan dapat menggunakan method perhitungan biaya dari superclass HitungBiaya tanpa perlu menuliskan ulang seluruh proses perhitungan.