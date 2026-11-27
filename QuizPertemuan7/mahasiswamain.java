package QuizPertemuan7;
import java.util.Scanner;

public class mahasiswamain {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        Mahasiswa MHS = null;

        System.out.println("=== INPUT DATA MAHASISWA ===");
        System.out.print("NIM = ");
        String nim = input.nextLine();
        System.out.print("Nama = ");
        String nama = input.nextLine();
        System.out.print("Nilai Tugas = ");
        int tugas = input.nextInt();
        System.out.print("Nilai UTS = ");
        int UTS = input.nextInt();
        System.out.print("Nilai UAS = ");
        int UAS = input.nextInt();

        MHS = new Mahasiswa(nim, nama, tugas, UTS, UAS);
        MHS.TampilkanData();

        
        input.close();
    }
}
