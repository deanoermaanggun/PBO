package Pertemuan5.ProjectAkhir;

import java.util.Scanner;

public class PetHotel {

    public static void Pemilik(String NamaPemilik, String NoHP, String alamat) {
        System.out.println();
        System.out.println("=== DATA PEMILIK ===");
        System.out.println("Nama Pemilik = " + NamaPemilik);
        System.out.println("Nomor HP = " + NoHP);
        System.out.println("Alamat = " + alamat);
    }

    public static void Hewan(String NamaHewan, String JenisHewan, String UmurHewan) {
        System.out.println();
        System.out.println("=== DATA HEWAN ===");
        System.out.println("Nama Hewan = " + NamaHewan);
        System.out.println("Jenis Hewan = " + JenisHewan);
        System.out.println("Umur Hewan = " + UmurHewan);
    }

    public static int HitungBiaya(int HargaPerHari, int LamaPenitipan) {
        HargaPerHari = 50000;
        int TotalBiaya = HargaPerHari * LamaPenitipan;

        if (LamaPenitipan > 7) {
            TotalBiaya = TotalBiaya - (TotalBiaya * 10 / 100);
        }
        return TotalBiaya;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;

        do {
            System.out.println();
            System.out.println("==================");
            System.out.println("SISTEM PET HOTEL");
            System.out.println("==================");
            System.out.println("1. Data Pemilik");
            System.out.println("2. Data Hewan");
            System.out.println("3. Total Biaya Penitipan");
            System.out.println("4. keluar program");
            System.out.print("Silahkan Pilih Menu: ");

            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1: // DATA PEMILIK HEWAN
                    System.out.print("Masukkan Nama Pemilik = ");
                    String NamaPemilik = input.nextLine();

                    System.out.print("Masukkan Nomor HP = ");
                    String NoHP = input.nextLine();

                    System.out.print("Masukkan Alamat Pemilik = ");
                    String alamat = input.nextLine();

                    Pemilik(NamaPemilik, NoHP, alamat);
                    break;

                case 2: // DATA HEWAN
                    System.out.println();
                    System.out.print("Masukkan Nama Hewan = ");
                    String NamaHewan = input.nextLine();

                    System.out.print("Masukkan Jenis Hewan = ");
                    String JenisHewan = input.nextLine();

                    System.out.print("Masukkan Umur Hewan = ");
                    String UmurHewan = input.nextLine();

                    Hewan(NamaHewan, JenisHewan, UmurHewan);
                    break;

                case 3: // BIAYA PER-HARI
                    System.out.println();
                    System.out.println("Harga Biaya per Hari = Rp50.000");
                    System.out.print("Lama Penitipan Hewan (hari) = ");

                    int LamaPenitipan = input.nextInt();

                    System.out.println("Harga Biaya Selama "
                            + LamaPenitipan + " Hari = "
                            + HitungBiaya(50000, LamaPenitipan));
                    break;

                case 4: // KELUAR PROGRAM
                    System.out.println("Anda keluar dari program");
                    break;

                default:
                    System.out.println("Pilihan Tidak Valid");
                    break;
            }

        } while (menu != 4);

        input.close();
    }
}
