# PERTEMUAN 8 – Quiz 3 (Hierarchical Inheritance)

## Deskripsi
Quiz 3 merupakan latihan pemrograman Java yang menerapkan konsep Inheritance atau pewarisan dalam Object Oriented Programming (OOP).

Program ini menggunakan studi kasus pendataan tenaga medis di rumah sakit, yaitu Dokter dan Perawat. Kedua jenis tenaga medis tersebut memiliki data umum yang diwarisi dari satu class induk, yaitu Person.

Program juga menggunakan Scanner untuk menerima input data secara langsung dari pengguna.

## Materi yang Dipelajari

### Hierarchical Inheritance
Hierarchical Inheritance merupakan konsep pewarisan ketika dua atau lebih subclass mewarisi atribut dan method dari satu superclass yang sama.

Pada program ini:
- Person merupakan superclass atau class induk.
- Dokter merupakan subclass yang mewarisi class Person.
- Perawat merupakan subclass yang mewarisi class Person.

### Scanner
Scanner merupakan class Java yang digunakan untuk menerima input dari pengguna melalui keyboard.

Pada program ini, Scanner digunakan untuk menginput nama, ID, umur, dan alamat Dokter maupun Perawat.

## Struktur Class

| Nama Class | Keterangan |
|---|---|
| Person | Class induk yang menyimpan data umum seseorang |
| Dokter | Class anak yang memiliki ID Dokter dan gaji |
| Perawat | Class anak yang memiliki ID Perawat dan salary |
| Orang | Class utama untuk menjalankan program |

## Implementasi dalam Program

Konsep Hierarchical Inheritance diterapkan dengan membuat class Person sebagai superclass yang memiliki atribut Nama, Umur, dan Alamat.

Selanjutnya, terdapat dua class turunan:

1. **Class Dokter**  
   Mewarisi class Person dan memiliki atribut tambahan berupa ID_Dokter serta gaji sebesar Rp10.000.000.

2. **Class Perawat**  
   Mewarisi class Person dan memiliki atribut tambahan berupa ID_Perawat serta salary sebesar Rp5.000.000.

3. **Class Orang (Main)**  
   Digunakan untuk membuat objek Dokter dan Perawat, menerima input data menggunakan Scanner, serta menampilkan informasi masing-masing tenaga medis.

4. **Penggunaan Scanner**  
   Program meminta pengguna memasukkan nama, ID, umur, dan alamat untuk masing-masing tenaga medis sebelum menampilkan seluruh data.

## Rincian Gaji

| Jabatan | Gaji |
|---|---:|
| Dokter | Rp10.000.000 |
| Perawat | Rp5.000.000 |

## Keterangan
Pada Quiz 3, program dibuat untuk memahami penerapan Hierarchical Inheritance melalui studi kasus pendataan tenaga medis. Class Dokter dan Perawat mewarisi atribut umum dari class Person, tetapi masing-masing memiliki atribut tambahan yang berbeda.

Melalui program ini, konsep pewarisan dapat diterapkan untuk mengelola data beberapa jenis pekerjaan dengan tetap menggunakan satu class induk yang sama.