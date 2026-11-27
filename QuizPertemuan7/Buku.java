package QuizPertemuan7;

public class Buku {
    String Judul;
    String Penulis;
    String TahunTerbit;

    public Buku(String Judul, String Penulis, String TahunTerbit){
        this.Judul = Judul;
        this.Penulis = Penulis;
        this.TahunTerbit = TahunTerbit;
    }

    public void TampilkanInfo(){
        System.out.println();
        System.out.println("===DATA BUKU===");
        System.out.println("Judul = " + Judul);
        System.out.println("Penulis = " + Penulis);
        System.out.println("Tahun Terbit = " + TahunTerbit);
    }
    
    public static void main(String[] args) {
        Buku buku1 = new Buku ("Pemrograman Java", "Andi", "2024");
        Buku buku2 = new Buku ("Dasar Pemrograman", "Budi", "2023");

        buku1.TampilkanInfo();
        buku2.TampilkanInfo();
    }
}
