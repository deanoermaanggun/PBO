# PERTEMUAN 8 – Quiz 2 (Inheritance)

## Deskripsi
Quiz 2 merupakan latihan pemrograman Java yang menerapkan konsep Inheritance atau pewarisan dalam Object Oriented Programming (OOP).

Program ini menggunakan studi kasus pengelompokan buah berdasarkan rasa, yaitu buah manis dan buah asam. Setiap kelompok memiliki beberapa jenis buah dengan informasi nama, warna, rasa, dan harga.

## Materi yang Dipelajari

### 1. Hierarchical Inheritance
Hierarchical Inheritance merupakan konsep pewarisan ketika dua atau lebih subclass mewarisi satu superclass yang sama.

Pada program ini, class BuahManis dan BuahAsam mewarisi class fruits.

### 2. Multilevel Inheritance
Multilevel Inheritance merupakan konsep pewarisan yang memiliki beberapa tingkatan class, yaitu class induk yang diwariskan kepada class anak, kemudian diwariskan kembali kepada class turunannya.

Pada program ini, class Melon dan Pisang mewarisi BuahManis, sedangkan class Lemon dan belimbing mewarisi BuahAsam.

## Struktur Class

| Nama Class | Keterangan |
|---|---|
| fruits | Superclass yang menjadi induk dari kelompok buah |
| BuahManis | Class turunan yang memiliki informasi rasa manis |
| BuahAsam | Class turunan yang memiliki informasi rasa asam |
| Melon | Jenis buah yang mewarisi BuahManis |
| Pisang | Jenis buah yang mewarisi BuahManis |
| Lemon | Jenis buah yang mewarisi BuahAsam |
| belimbing | Jenis buah yang mewarisi BuahAsam |
| Buah | Class utama untuk menjalankan program |

## Implementasi dalam Program

Konsep Inheritance diterapkan dengan membuat class fruits sebagai superclass yang menjadi induk dari dua kelompok buah, yaitu BuahManis dan BuahAsam.

Implementasi yang dilakukan meliputi:

1. **Class fruits**  
   Menjadi class induk yang memiliki atribut Nama sebagai atribut dasar untuk kelompok buah.

2. **Class BuahManis**  
   Mewarisi class fruits dan memiliki atribut rasa dengan nilai "Manis", serta method inforasa1() untuk menampilkan informasi rasa buah.

3. **Class BuahAsam**  
   Mewarisi class fruits dan memiliki atribut rasa dengan nilai "Asam", serta method inforasa2() untuk menampilkan informasi rasa buah.

4. **Class Melon dan Pisang**  
   Mewarisi class BuahManis. Kedua class memiliki informasi nama buah, warna, dan harga masing-masing.

5. **Class Lemon dan belimbing**  
   Mewarisi class BuahAsam. Kedua class memiliki informasi nama buah, warna, dan harga masing-masing.

6. **Class Buah (Main)**  
   Digunakan untuk membuat objek dari masing-masing jenis buah dan menampilkan informasi nama, warna, rasa, serta harga buah.

## Daftar Buah

### Buah Manis
| Nama Buah | Warna | Rasa | Harga |
|---|---|---|---:|
| Melon | Hijau | Manis | Rp35.000 |
| Pisang | Kuning | Manis | Rp20.000 |

### Buah Asam
| Nama Buah | Warna | Rasa | Harga |
|---|---|---|---:|
| Lemon | Kuning | Asam | Rp5.000 |
| Belimbing | Hijau | Asam | Rp10.000 |

## Keterangan
Pada Quiz 2, program dibuat untuk memahami penerapan konsep pewarisan melalui pengelompokan buah berdasarkan rasa. Program menggunakan class induk dan beberapa class turunan yang memiliki atribut serta method sesuai kelompok buahnya.

Melalui program ini, konsep Hierarchical Inheritance dan Multilevel Inheritance dapat dipahami melalui hubungan pewarisan antarclass yang memiliki beberapa tingkatan.