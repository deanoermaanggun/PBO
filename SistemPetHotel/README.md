# SISTEM PET HOTEL

## Deskripsi
Sistem Pet Hotel merupakan program sederhana berbasis Java yang dibuat untuk membantu proses pendataan pemilik hewan, pendataan hewan peliharaan, serta perhitungan biaya penitipan hewan.

Program ini dirancang untuk menggambarkan proses pelayanan penitipan hewan pada sebuah pet hotel, mulai dari memasukkan data pemilik dan hewan hingga menghitung total biaya berdasarkan jenis layanan dan lama penitipan.

Sistem Pet Hotel ini secara khusus hanya menyediakan layanan penitipan untuk dua jenis hewan, yaitu **kucing dan anjing**.

## Fitur Program
- **Pendataan Pemilik:** Memasukkan dan menyimpan informasi pemilik hewan.
- **Pendataan Hewan:** Mengelola informasi hewan peliharaan, meliputi nama, jenis, umur, ras, jenis kelamin, dan berat badan.
- **Pilihan Jenis Hewan:** Menyediakan dua pilihan hewan yang dapat dititipkan, yaitu kucing dan anjing.
- **Informasi Khusus Hewan:** Menampilkan informasi tambahan sesuai jenis hewan, seperti makanan dan kebiasaan kucing maupun anjing.
- **Pilihan Layanan:** Menyediakan dua jenis layanan penitipan, yaitu VIP dan Reguler.
- **Perhitungan Biaya:** Menghitung biaya penitipan berdasarkan jenis layanan dan lama penitipan.
- **Perhitungan Diskon:** Memberikan diskon 10% untuk penitipan selama 7 hari atau lebih.
- **Perhitungan Total Biaya:** Menampilkan total biaya yang harus dibayarkan setelah perhitungan diskon.

## Jenis Hewan

Sistem ini hanya menerima dua jenis hewan peliharaan:

| Jenis Hewan | Class |
|---|---|
| Kucing | Kucing |
| Anjing | Anjing |

## Jenis Layanan

| Jenis Layanan | Biaya per Hari |
|---|---:|
| VIP | Rp100.000 |
| Reguler | Rp50.000 |

## Struktur Program
Program Sistem Pet Hotel terdiri dari beberapa class yang memiliki fungsi masing-masing:

- **DataPemilik:** Mengelola data pemilik hewan.
- **DataHewan:** Mengelola data umum hewan peliharaan yang dititipkan.
- **Kucing:** Merupakan subclass dari DataHewan yang mengelola informasi khusus kucing.
- **Anjing:** Merupakan subclass dari DataHewan yang mengelola informasi khusus anjing.
- **HitungBiaya:** Mengatur proses perhitungan biaya penitipan dan diskon.
- **KamarVIP:** Mengatur layanan penitipan VIP dengan tarif Rp100.000 per hari.
- **KamarReguler:** Mengatur layanan penitipan Reguler dengan tarif Rp50.000 per hari.
- **PET_HOTEL:** Merupakan class utama yang menjalankan program dan menghubungkan seluruh class.

## Konsep Pemrograman Berorientasi Objek (PBO)
Dalam pengembangannya, program ini menerapkan beberapa konsep dasar Pemrograman Berorientasi Objek (PBO), yaitu:

- **Encapsulation:** Menggunakan atribut dan method untuk mengelola serta mengakses data pemilik dan hewan.
- **Inheritance:** Class Kucing dan Anjing mewarisi atribut serta method dari class DataHewan.
- **Polymorphism:** Menggunakan method overriding pada class Kucing dan Anjing untuk menampilkan informasi hewan sesuai jenisnya.
- **Exception Handling:** Menggunakan try-catch untuk menangani kesalahan input, seperti ketika pengguna memasukkan tipe data yang tidak sesuai atau memasukkan pilihan yang tidak valid, sehingga program dapat berjalan dengan lebih baik tanpa langsung berhenti akibat kesalahan input.

## Alur Kerja Program
1. Pengguna memilih menu yang tersedia pada program.
2. Pengguna memasukkan data pemilik hewan.
3. Pengguna memasukkan data hewan yang akan dititipkan.
4. Pengguna memilih jenis hewan, yaitu kucing atau anjing.
5. Program menampilkan informasi hewan sesuai jenis yang dipilih.
6. Pengguna memilih jenis layanan penitipan, yaitu VIP atau Reguler.
7. Pengguna memasukkan lama penitipan hewan.
8. Program menghitung biaya berdasarkan layanan yang dipilih.
9. Program menghitung diskon apabila memenuhi ketentuan.
10. Program menampilkan total biaya penitipan.
