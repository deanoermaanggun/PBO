# SISTEM PET HOTEL

## Deskripsi
Sistem Pet Hotel merupakan program sederhana berbasis Java yang dibuat untuk membantu proses pendataan pemilik hewan, pendataan hewan peliharaan, serta perhitungan biaya penitipan hewan.

Program ini dirancang untuk menggambarkan proses pelayanan penitipan hewan pada sebuah pet hotel, mulai dari memasukkan data pemilik dan hewan hingga menghitung total biaya berdasarkan jenis layanan dan lama penitipan.

## Fitur Program
- **Pendataan Pemilik:** Memasukkan dan menyimpan informasi pemilik hewan.
- **Pendataan Hewan:** Mengelola informasi hewan yang akan dititipkan, seperti nama, jenis, dan umur hewan.
- **Pilihan Layanan:** Menyediakan dua jenis layanan penitipan, yaitu VIP dan Reguler.
- **Perhitungan Biaya:** Menghitung biaya penitipan berdasarkan jenis layanan dan lama penitipan.
- **Perhitungan Diskon:** Memberikan diskon 10% untuk penitipan selama 7 hari atau lebih.
- **Perhitungan Total Biaya:** Menampilkan total biaya yang harus dibayarkan setelah perhitungan diskon.

## Jenis Layanan

| Jenis Layanan | Biaya per Hari |
|---|---:|
| VIP | Rp100.000 |
| Reguler | Rp50.000 |

## Struktur Program
Program Sistem Pet Hotel terdiri dari beberapa class yang memiliki fungsi masing-masing:

- **DataPemilik:** Mengelola data pemilik hewan.
- **DataHewan:** Mengelola data hewan peliharaan yang dititipkan.
- **HitungBiaya:** Mengatur proses perhitungan biaya penitipan dan diskon.
- **KamarVIP:** Mengatur layanan penitipan VIP dengan tarif Rp100.000 per hari.
- **KamarReguler:** Mengatur layanan penitipan Reguler dengan tarif Rp50.000 per hari.
- **PET_HOTEL:** Merupakan class utama yang menjalankan program dan menghubungkan seluruh class.

## Alur Kerja Program
1. Pengguna memilih menu yang tersedia pada program.
2. Pengguna memasukkan data pemilik hewan.
3. Pengguna memasukkan data hewan yang akan dititipkan.
4. Pengguna memilih jenis layanan penitipan, yaitu VIP atau Reguler.
5. Pengguna memasukkan lama penitipan hewan.
6. Program menghitung biaya berdasarkan layanan yang dipilih.
7. Program menghitung diskon apabila memenuhi ketentuan.
8. Program menampilkan total biaya penitipan.

## Keterangan
Program Sistem Pet Hotel merupakan proyek pembelajaran Pemrograman Berorientasi Objek (PBO) yang dikembangkan secara bertahap dengan menerapkan konsep dasar Java dan OOP.