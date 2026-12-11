# PRAKTIKUM 11 – EXCEPTION HANDLING

## Soal 1 – Tebak Output

### Output Program ###

```text
PS D:\ANGGUN\Pemrograman Anggun\PBO>  & 'c:\Users\HP\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HP\AppData\Roaming\Code\User\workspaceStorage\0f3b5f9f15d22b2bd5ec59967ad93d5e\redhat.java\jdt_ws\PBO_154b27cb\bin' 'Pertemuan11.soal1' 
A
C
D
E
PS D:\ANGGUN\Pemrograman Anggun\PBO> 
```

### Penjelasan ###

Output yang muncul adalah A, C, D, dan E. Huruf B tidak ikut tercetak karena terjadi exception pada perintah angka[3]. Hal ini karena array angka hanya memiliki tiga elemen dengan indeks 0 sampai 2, sehingga ketika program mencoba mengakses indeks ke-3, terjadi ArrayIndexOutOfBoundsException.

Exception tersebut kemudian ditangani oleh blok catch, sehingga huruf C ditampilkan. Setelah itu, blok finally tetap dijalankan meskipun terjadi exception, sehingga huruf D ditampilkan. Selanjutnya, program melanjutkan eksekusi ke perintah setelah blok try-catch-finally dan menampilkan huruf E.

Dengan demikian, huruf B tidak muncul karena eksekusi pada blok try langsung berpindah ke blok catch ketika exception terjadi, sehingga perintah untuk menampilkan huruf B dilewati.

## Soal 2 - Identifikasi Jenis Exception
1.  int hasil = 15 / 0;

    Exception: ArithmeticException

    Terjadi karena program melakukan operasi pembagian bilangan bulat dengan angka nol, yang tidak diperbolehkan dalam Java.

2.  String nama = null; System.out.println(nama.length());

    Exception: NullPointerException

    Terjadi karena program mencoba memanggil method length() pada variabel nama yang belum memiliki objek atau bernilai null.

3.  int nilai = Integer.parseInt("sepuluh");

    Exception: NumberFormatException

    Terjadi karena method Integer.parseInt() digunakan untuk mengubah String menjadi tipe data integer, tetapi teks "sepuluh" bukan merupakan format angka yang valid.

4.  int[] data = {1, 2}; System.out.println(data[5]);

    Exception: ArrayIndexOutOfBoundsException

    Terjadi karena program mencoba mengakses indeks ke-5, sedangkan array data hanya memiliki dua elemen dengan indeks 0 dan 1.

## Soal 3 - Cari dan Perbaiki Bug (Debugging)
Sebelum Perbaikan 
```text
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

Setelah Perbaikan
```text
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
            break;
            } 
            catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine()
            }
            catch (Exception e) {
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }   
        }  sc.close();
    }
}
```
### Penjelasan Perbaikan
**Package:** Menambahkan package Pertemuan11; untuk menentukan bahwa class soal3 berada di dalam   package Pertemuan11.

**Import:**  Menambahkan import java.util.InputMismatchException; untuk menggunakan class exception yang menangani kesalahan input dengan tipe data yang tidak sesuai. Selain itu, import java.util.Scanner; digunakan agar program dapat menerima input dari pengguna.

**Public Class:** Menambahkan public class soal3 sebagai deklarasi class dengan nama yang sama seperti file Java.

**Public Static Void Main:** Menambahkan public static void main(String[] args) sebagai method utama yang menjadi titik awal program dijalankan.

**Urutan Catch:** Menukar posisi kedua blok catch, yaitu meletakkan catch (InputMismatchException e) terlebih dahulu sebelum catch (Exception e). Hal ini dilakukan karena InputMismatchException merupakan turunan dari Exception, sehingga exception yang lebih spesifik harus ditangani terlebih dahulu.

**Sc.nextLine():** Ditambahkan pada blok catch untuk membersihkan input yang salah agar program dapat meminta input kembali dan tidak mengalami perulangan tanpa henti.

**Sc.close():** Digunakan untuk menutup Scanner setelah proses input selesai.

## Soal 4 - Penggunaan throw dan throws
**Output**

```text
PS D:\ANGGUN\Pemrograman Anggun\PBO>  & 'c:\Users\HP\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HP\AppData\Roaming\Code\User\workspaceStorage\0f3b5f9f15d22b2bd5ec59967ad93d5e\redhat.java\jdt_ws\PBO_154b27cb\bin' 'Pertemuan11.soal4' 

Saldo tidak mencukupi

PS D:\ANGGUN\Pemrograman Anggun\PBO> 
```

**Penjelasan**

**Throws Exception:** Ditambahkan pada deklarasi method tarikSaldo() untuk menyatakan bahwa method tersebut dapat melempar exception dan penanganannya diserahkan kepada pemanggil method.

**Throw:** Digunakan untuk melempar exception secara langsung ketika kondisi tertentu terpenuhi. Jika jumlah kurang dari atau sama dengan 0, program akan melempar exception dengan pesan "Jumlah penarikan harus lebih dari 0". Jika jumlah penarikan melebihi saldo, program akan melempar exception dengan pesan "Saldo tidak mencukupi".

**Try-Catch:** Digunakan pada method main() untuk memanggil method tarikSaldo() sekaligus menangani exception yang mungkin terjadi.

**e.getMessage():** Digunakan untuk mengambil dan menampilkan pesan kesalahan dari exception yang terjadi.

## Soal 5 - Praktik Ngoding (Multi-catch + Loop + finally)

**Output**

```text
PS D:\ANGGUN\Pemrograman Anggun\PBO>  & 'c:\Users\HP\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\HP\AppData\Roaming\Code\User\workspaceStorage\0f3b5f9f15d22b2bd5ec59967ad93d5e\redhat.java\jdt_ws\PBO_154b27cb\bin' 'Pertemuan11.soal5' 

Masukkan bilangan a: sembilan
Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 9
Masukkan bilangan b: 0
Tidak dapat melakukan pembagian dengan 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 9
Masukkan bilangan b: 3
Hasil pembagian: 3
--- Proses pengecekan selesai ---

PS D:\ANGGUN\Pemrograman Anggun\PBO> 
```
**Penjelasan**

**Import:** Menambahkan java.util.Scanner untuk menerima input dari pengguna dan java.util.InputMismatchException untuk menangani kesalahan input yang bukan berupa angka.

**While (true):** Digunakan agar program terus melakukan perulangan sampai proses pembagian berhasil. Perulangan dihentikan menggunakan break ketika tidak terjadi exception.

**Try:** Digunakan untuk menjalankan proses input dua bilangan dan melakukan operasi pembagian.

**Multi-Catch:** Menggunakan catch (InputMismatchException | ArithmeticException e) untuk menangani dua jenis exception dalam satu blok catch. instanceof digunakan untuk membedakan jenis kesalahan yang terjadi.

**Sc.nextLine():** Digunakan untuk membersihkan input yang salah ketika pengguna memasukkan karakter selain angka agar program dapat menerima input baru.

**Finally:** Digunakan untuk menampilkan pesan "--- Proses pengecekan selesai ---" setiap kali satu percobaan selesai, baik berhasil maupun mengalami exception.

**Break:** Digunakan untuk menghentikan perulangan ketika pembagian berhasil dilakukan.

**Sc.close():** Digunakan untuk menutup Scanner setelah proses input selesai.