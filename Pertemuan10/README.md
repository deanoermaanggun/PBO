# PERTEMUAN 10 – Polimorfisme

## Deskripsi
Program ini dibuat untuk memenuhi Quiz Pertemuan 10 pada mata kuliah Pemrograman Berorientasi Objek (PBO). Program membahas penerapan konsep **Inheritance dan Polimorfisme** menggunakan studi kasus hewan berdasarkan cara berkembang biak, yaitu melahirkan dan bertelur.

## Struktur Class
Program ini menggunakan struktur multilevel inheritance dengan susunan sebagai berikut:

- **Hewan (Superclass):** Menyimpan atribut nama dan umur serta method informasi hewan dan berkembang biak.
- **melahirkan (Subclass):** Mewarisi class Hewan dan menjadi induk bagi class Sapi dan Kucing.
- **bertelur (Subclass):** Mewarisi class Hewan dan menjadi induk bagi class Ayam dan Burung.
- **Sapi:** Memiliki informasi makanan berupa rumput dan habitat peternakan.
- **Kucing:** Memiliki informasi makanan berupa ikan dan habitat rumah.
- **Ayam:** Memiliki informasi makanan berupa biji-bijian dan habitat kandang.
- **Burung:** Memiliki informasi makanan berupa biji-bijian dan habitat pepohonan.
- **main:** Digunakan untuk menjalankan program, menerima input, dan menampilkan informasi setiap hewan.

## Konsep PBO yang Diterapkan

1. **Inheritance:** Menggunakan pewarisan bertingkat (Multilevel Inheritance), yaitu class Sapi dan Kucing mewarisi class melahirkan, sedangkan Ayam dan Burung mewarisi class bertelur.
2. **Encapsulation:** Menggunakan access modifier `private` pada atribut nama dan umur di superclass Hewan, serta mengaksesnya melalui getter.
3. **Constructor:** Digunakan untuk memberikan nilai awal pada objek hewan.
4. **Keyword super:** Digunakan untuk memanggil constructor dan method dari superclass.
5. **Method Overriding:** Setiap jenis hewan memiliki implementasi method `BerkembangBiak()` yang berbeda.
6. **Polimorfisme:** Menggunakan referensi superclass `Hewan` untuk menunjuk objek Sapi, Kucing, Ayam, dan Burung sehingga menghasilkan perilaku yang berbeda sesuai objeknya.

## Alur Program
1. Pengguna memasukkan nama dan umur setiap hewan melalui Scanner.
2. Data diteruskan melalui constructor menggunakan `super()`.
3. Program menampilkan informasi nama, umur, makanan, dan habitat setiap hewan.
4. Program menampilkan cara berkembang biak masing-masing hewan.
5. Program menjalankan polimorfisme dengan menggunakan referensi superclass Hewan.

## Kesimpulan
Melalui program ini, dapat dipahami bahwa inheritance memungkinkan sebuah class mewarisi atribut dan method dari class induknya. Sementara itu, polimorfisme memungkinkan satu method memiliki perilaku yang berbeda sesuai dengan objek yang menjalankannya. Program ini juga menerapkan constructor, encapsulation, keyword `super`, dan method overriding sebagai bagian dari konsep Pemrograman Berorientasi Objek.