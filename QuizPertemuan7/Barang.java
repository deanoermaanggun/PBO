package QuizPertemuan7;

public class Barang {
    private String KodeBarang;
    private String NamaBarang;
    private int Harga;
    private int Stok;

    public Barang (String KodeBarang, String NamaBarang, int Harga, int Stok){
        this.KodeBarang = KodeBarang;
        this.NamaBarang = NamaBarang;
        if(Harga > 0 ){
            this.Harga = Harga;
        }
        else{
            System.out.println("Harga TIDAK VALID");
        }

        if(Stok >= 0){
            this.Stok = Stok;
        }
        else{
            System.out.println("Stok TIDAK VALID");
        }
    }

    public String getKodeBarang(){
        return KodeBarang;
    }
    public String getNamaBarang(){
        return NamaBarang;
    }
    public int getHarga(){
        return Harga;
    }
    public int getStok(){
        return Stok;
    }

    public int TambahStok(int jumlah){
        if(jumlah > 0){
            Stok += jumlah;
            System.out.println("Stok Berhasil ditambahkan");
            return Stok;
        }
        else{
            System.out.println("Jumlah yang diinputkan Tidak VALID");
            return 0;
        }
    }
    
    public int JualBarang(int jumlah){
        if(jumlah > 0 && jumlah <= Stok ){
            System.out.println("Pembelian berhasil, Stok Berkurang");
            return Stok -= jumlah;
        }
        else{
            System.out.println("Pembelian Gagal");
            return 0;
        }
    }
    public int HitungTotal(int Jumlah){
        return Harga * Jumlah;
    }
}
