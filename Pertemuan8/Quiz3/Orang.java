package Pertemuan8.Quiz3;
import java.util.Scanner;

class Person {
    String Nama;
    int Umur;
    String Alamat;
}
class Dokter extends Person{
    String ID_Dokter;
    int gaji = 10000000;
}
class Perawat extends Person{
    String ID_Perawat;
    int salary = 5000000;
}
public class Orang{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Dokter DTR = new Dokter();
        Perawat PWT = new Perawat();

        System.out.print("Masukkan Nama Dokter = ");
        DTR.Nama = input.nextLine();
        System.out.print("Masukkan ID Dokter = ");
        DTR.ID_Dokter = input.nextLine();
        System.out.print("Umur Dokter = ");
        DTR.Umur = input.nextInt();
        input.nextLine();
        System.out.print("Masukkan Alamat Dokter = ");
        DTR.Alamat = input.nextLine();

        System.out.print("\nMasukkan Nama Perawat = ");
        PWT.Nama = input.nextLine();
        System.out.print("Masukkan ID Perawat = ");
        PWT.ID_Perawat = input.nextLine();
        System.out.print("Umur Perawat = ");
        PWT.Umur = input.nextInt();
        input.nextLine();
        System.out.print("Masukkan Alamat Perawat = ");
        PWT.Alamat = input.nextLine();
        
        System.out.println("\n=== Data Dokter ===");
        System.out.println("Nama = " + DTR.Nama);
        System.out.println("ID Dokter= " + DTR.ID_Dokter);
        System.out.println("Umur = " + DTR.Umur);
        System.out.println("Alamat = " + DTR.Alamat);
        System.out.println("Salary = " + DTR.gaji);

        System.out.println("\n===Data Perawat ===");
        System.out.println("Nama = " + PWT.Nama);
        System.out.println("ID Perawat = " + PWT.ID_Perawat);
        System.out.println("Umur = " + PWT.Umur);
        System.out.println("Alamat = " + PWT.Alamat);
        System.out.println("Salary = " + PWT.salary);

        input.close();
    }
}

