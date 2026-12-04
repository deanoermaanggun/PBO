# PERTEMUAN 8 – Quiz 1 (Hierarchical Inheritance)

## Deskripsi
Quiz 1 merupakan latihan pemrograman Java yang menerapkan konsep Inheritance atau pewarisan dalam Object Oriented Programming (OOP).

Program ini menggunakan studi kasus penggajian karyawan dengan dua jenis pekerjaan, yaitu Lecturer dan Manajer. Kedua class tersebut memiliki class induk yang sama, yaitu Employe.

## Materi yang Dipelajari

### Hierarchical Inheritance
Hierarchical Inheritance merupakan konsep pewarisan ketika dua atau lebih subclass mewarisi atribut dan method dari satu superclass yang sama.

Pada program ini:
- Employe merupakan superclass atau class induk.
- Lecturer merupakan subclass yang mewarisi class Employe.
- Manajer merupakan subclass yang mewarisi class Employe.

## Struktur Class

| Nama Class | Keterangan |
|---|---|
| Employe | Class induk yang menyimpan data karyawan dan gaji pokok |
| Lecturer | Class anak yang memiliki tambahan benefits |
| Manajer | Class anak yang memiliki tambahan bonus |
| Main | Class utama untuk menjalankan program |

## Implementasi dalam Program

Konsep Hierarchical Inheritance diterapkan dengan membuat class Employe sebagai class induk yang memiliki atribut Nama, Umur, Alamat, dan salary.

Selanjutnya, terdapat dua class turunan:

1. **Class Lecturer**  
   Mewarisi atribut dari class Employe dan memiliki tambahan atribut benefits sebesar Rp5.000.000.

2. **Class Manajer**  
   Mewarisi atribut dari class Employe dan memiliki tambahan atribut bonus sebesar Rp6.000.000.

3. **Class Main**  
   Digunakan untuk membuat objek Lecturer dan Manajer, mengisi data masing-masing karyawan, serta menampilkan informasi dan total gaji.

## Rincian Gaji

| Jabatan | Gaji Pokok | Tambahan | Total Gaji |
|---|---:|---:|---:|
| Lecturer | Rp8.000.000 | Rp5.000.000 | Rp13.000.000 |
| Manajer | Rp8.000.000 | Rp6.000.000 | Rp14.000.000 |


## Keterangan
Pada Quiz 1, program dibuat untuk memahami penerapan Hierarchical Inheritance melalui studi kasus penggajian karyawan. Dengan menggunakan satu class induk dan dua class turunan, atribut umum karyawan dapat digunakan kembali tanpa harus ditulis ulang pada setiap class turunan.