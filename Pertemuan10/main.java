package QuizPert10;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hewan hewan = new Hewan(null, 0);
        hewan.BerkembangBiak();

        System.out.println();

        // SAPI
        System.out.println("=== INPUT DATA SAPI ===");
        System.out.print("Masukkan Nama Sapi = ");
        String namaSapi = input.nextLine();
        System.out.print("Masukkan Umur Sapi = ");
        int umurSapi = input.nextInt();
        input.nextLine();

        Sapi S = new Sapi(namaSapi, umurSapi);
        System.out.println("=== DATA SAPI ===");
        S.infoSapi();
        S.BerkembangBiak();

        // KUCING
        System.out.println("\n=== INPUT DATA KUCING ===");
        System.out.print("Masukkan Nama Kucing = ");
        String namaKucing = input.nextLine();
        System.out.print("Masukkan Umur Kucing = ");
        int umurKucing = input.nextInt();
        input.nextLine();

        Kucing K = new Kucing(namaKucing, umurKucing);
        System.out.println("=== DATA KUCING ===");
        K.infoKucing();
        K.BerkembangBiak();

        // AYAM
        System.out.println("\n=== INPUT DATA AYAM ===");
        System.out.print("Masukkan Nama Ayam = ");
        String namaAyam = input.nextLine();
        System.out.print("Masukkan Umur Ayam = ");
        int umurAyam = input.nextInt();
        input.nextLine();

        Ayam A = new Ayam(namaAyam, umurAyam);
        System.out.println("=== DATA AYAM ===");
        A.infoAyam();
        A.BerkembangBiak();

        // BURUNG
        System.out.println("\n=== INPUT DATA BURUNG ===");
        System.out.print("Masukkan Nama Burung = ");
        String namaBurung = input.nextLine();
        System.out.print("Masukkan Umur Burung = ");
        int umurBurung = input.nextInt();

        Burung B = new Burung(namaBurung, umurBurung);
        System.out.println("=== DATA BURUNG ===");
        B.infoBurung();
        B.BerkembangBiak();

        input.close();

    }

}
