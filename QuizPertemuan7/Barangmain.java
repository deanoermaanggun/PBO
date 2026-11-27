package QuizPertemuan7;
import java.util.Scanner;

public class Barangmain {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        Barang brg = new Barang ("KD001", "Keyboard", 150000, 5);

        int menu;
        do{
            System.out.println();
            System.out.println("====MENU TOKO===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu = ");
            menu = input.nextInt();
            input.nextLine();

            switch(menu){
                case 1:
                    System.out.println();
                    System.out.println("====BARANG====");
                    System.out.println("Kode Barang = " + brg.getKodeBarang());
                    System.out.println("Nama Barang = " + brg.getNamaBarang());
                    System.out.println("Harga = " + brg.getHarga());
                    System.out.println("Stok = " + brg.getStok());
                    break;
                case 2:
                    System.out.println();
                    System.out.println("===TAMBAH STOK===");
                    System.out.println("Nama Barang = " + brg.getNamaBarang());
                    System.out.println("Stok = " + brg.getStok());
                    System.out.print("Input Jumlah Stok yang ingin ditambahkan = ");
                    int jumlah = input.nextInt();
                    brg.TambahStok(jumlah);
                    
                    System.out.println("Stok Berhasil ditambahkan, Stok sekarang = " + brg.getStok());
                    break;
                case 3:
                    System.out.println();
                    System.out.print("Jumlah beli = ");
                    int jumlahbeli = input.nextInt();
                    brg.JualBarang(jumlahbeli);
                    
                    int harga = brg.HitungTotal(jumlahbeli);
                    if(harga >= 500000){
                        double diskon = harga * 0.10;
                        double TotalBayar = harga - diskon;

                        System.out.println("");
                        System.out.println("===== STRUK PEMBELIAN =====");
                        System.out.println("Nama Barang = " + brg.getNamaBarang());
                        System.out.println("Harga = " + brg.getHarga());
                        System.out.println("Jumlah = " + jumlahbeli);
                        System.out.println("Subtotal = " + brg.HitungTotal(jumlahbeli));
                        System.out.println("Diskon 10% = " + diskon);
                        System.out.println("Total Bayar = " + TotalBayar);
                        System.out.println("Sisa Stok = " + brg.getStok());
                        System.out.println("Transaksi Berhasil");
                    }
                    else{

                        System.out.println("");
                        System.out.println("===== STRUK PEMBELIAN =====");
                        System.out.println("Nama Barang = " + brg.getNamaBarang());
                        System.out.println("Harga = " + brg.getHarga());
                        System.out.println("Jumlah = " + jumlahbeli);
                        System.out.println("Subtotal = " + brg.HitungTotal(jumlahbeli));
                        System.out.println("Total Bayar = " + harga);
                        System.out.println("Sisa Stok = " + brg.getStok());
                        System.out.println("Transaksi Berhasil");
                    }
                    break;
                case 4:
                    System.out.println("Keluar");
                    break;
                default:
                    System.out.println("Tidak Valid");
                    break;
            }
        }while(menu != 4);
        input.close();
    }
}
