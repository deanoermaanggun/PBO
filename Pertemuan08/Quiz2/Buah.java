package Pertemuan8.Quiz2;

class fruits {
    String Nama;
}
class BuahManis extends fruits{
    String rasa = "Manis";
    void inforasa1 () {
        System.out.println("Rasa Buah = " + rasa );
    }
}
class Melon extends BuahManis{
    String Nama = "Melon";
    String Warna = "Hijau";
    int Price = 35000;
}
class Pisang extends BuahManis{
    String Nama = "Pisang";
    String Warna = "Kuning";
    int Price = 20000;

}
class BuahAsam extends fruits{
    String rasa = "Asam";
    void inforasa2 (){
        System.out.println("Rasa Buah = " + rasa);
    }
}
class Lemon extends BuahAsam{
    String Nama = "Lemon";
    String Warna = "Kuning";
    int Price = 5000;
}
class belimbing extends BuahAsam{
    String Nama = "Belimbing";
    String Warna = "Hijau";
    int Price = 10000;
}
public class Buah{
public static void main(String[] args) {
        Melon M = new Melon();
        Pisang P = new Pisang();
        Lemon L = new Lemon();
        belimbing B = new belimbing();

        System.out.print("Masukkan ");

        System.out.println("=== DAFTAR BUAH MANIS ===");
        System.out.println("Nama Buah = " + M.Nama);
        System.out.println("Warna = " + M.Warna);
        M.inforasa1();
        System.out.println("Harga = " + M.Price);
        System.out.println("=============================");
        System.out.println("Nama Buah = " + P.Nama);
        System.out.println("Warna = " + P.Warna);
        P.inforasa1();
        System.out.println("Harga = " + P.Price);
        System.out.println("=============================");
        System.out.println("Nama Buah = " + L.Nama);
        System.out.println("Warna = " + L.Warna);
        L.inforasa2();
        System.out.println("Harga = " + B.Price);
        System.out.println("=============================");
        System.out.println("Nama Buah = " + B.Nama);
        System.out.println("Warna = " + B.Warna);
        B.inforasa2();
        System.out.println("Harga = " + B.Price);
    }
}