# PERTEMUAN 7 – Memory Management

## Deskripsi
Pada pertemuan ini, materi yang dipelajari adalah **Memory Management** atau manajemen memori dalam pemrograman Java. Memory Management merupakan proses pengelolaan memori yang digunakan oleh program selama dijalankan. Java menggunakan JVM (Java Virtual Machine) untuk mengatur penggunaan memori secara otomatis.

## Materi yang Dipelajari
- Pengertian Memory Management.
- Stack Memory dan Heap Memory.
- Proses alokasi memori ketika objek dibuat.
- Garbage Collection dalam Java.
- Peran JVM dalam pengelolaan memori.

## Struktur Program
Program yang digunakan adalah Sistem Pet Hotel, yang terdiri dari beberapa class:
- `DataPemilik` – Menyimpan data pemilik hewan.
- `DataHewan` – Menyimpan data hewan yang dititipkan.
- `HitungBiaya` – Mengelola perhitungan biaya penitipan.
- `PET_HOTEL` – Menjalankan program utama dan menghubungkan class lainnya.

## Implementasi Memory Management dalam Program

Pada program Sistem Pet Hotel, konsep Memory Management diterapkan secara dasar melalui penggunaan objek dan variabel selama program dijalankan.

1. **Heap Memory**  
   Ketika program membuat objek dari class `DataPemilik`, `DataHewan`, dan `HitungBiaya` menggunakan keyword `new`, objek tersebut disimpan di Heap Memory.

2. **Stack Memory**  
   Variabel lokal yang digunakan untuk menampung data pemilik, data hewan, dan lama penitipan dikelola melalui Stack Memory selama method dijalankan. Referensi objek juga digunakan untuk menunjuk objek yang berada di Heap Memory.

3. **Garbage Collection**  
   Java memiliki Garbage Collection yang secara otomatis membantu membersihkan objek yang sudah tidak digunakan dan tidak lagi dapat dijangkau oleh program. Proses ini dikelola oleh JVM tanpa harus menghapus objek secara manual.


## Keterangan
Source code yang digunakan pada pertemuan ini masih menggunakan program Sistem Pet Hotel dari Pertemuan 6. Perbedaannya terletak pada materi pembelajaran, yaitu memahami konsep dasar Memory Management melalui penggunaan objek dan variabel serta proses pengelolaan memori secara otomatis dalam Java.