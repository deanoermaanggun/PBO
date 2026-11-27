package QuizPertemuan7;

public class Mahasiswa {
    private String NIM;
    private String Nama;
    private int NilaiTugas;
    private int NilaiUTS;
    private int NilaiUAS;

    public Mahasiswa(String NIM, String Nama, int NilaiTugas, int NilaiUTS, int NilaiUAS){
        this.NIM = NIM;
        this.Nama = Nama;
        setNilaiTugas(NilaiTugas);
        setNilaiUTS(NilaiUTS);
        setNilaiUAS(NilaiUAS);
    }
    public void setNIM(String NIM){
        this.NIM = NIM;
    }
    public void setNama(String Nama){
        this.Nama = Nama;
    }
    public void setNilaiTugas(int NilaiTugas){
        if(NilaiTugas >= 0 && NilaiTugas <= 100){
            this.NilaiTugas = NilaiTugas;
        }
        else{
            System.out.println("Nilai TIDAK VALID");
        }
    }
    public void setNilaiUTS(int NilaiUTS){
        if(NilaiUTS >= 0 && NilaiUTS <= 100){
            this.NilaiUTS = NilaiUTS;
        }
        else{
            System.out.println("Nilai TIDAK VALID");
        }
    }
    public void setNilaiUAS(int NilaiUAS){
        if(NilaiUAS >= 0 && NilaiUAS <= 100){
            this.NilaiUAS = NilaiUAS;
        }
        else{
            System.out.println("Nilai TIDAK VALID");
        }
    }
    public String getNIM(){
        return NIM;
    }
    public String getNama(){
        return Nama;
    }
    public int getNilaiTugas(){
        return NilaiTugas;
    }
    public int getNilaiUTS(){
        return NilaiUTS;
    }
    public int getNilaiUAS(){
        return NilaiUAS;
    }

    public double HitungNilaiAkhir(){
        return (NilaiTugas * 0.30) + (NilaiUTS * 0.30) + (NilaiUAS * 0.40);
    }
    public String tentukanStatus(){
        if(HitungNilaiAkhir() >= 60 ){
            return "LULUS";
        }
        else{
            return "TIDAK LULUS";
        }
    }
    
    public void TampilkanData(){
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM = " + getNIM());
        System.out.println("Nama = " + getNama());
        System.out.println("Nilai Tugas = " + getNilaiTugas());
        System.out.println("Nilai UTS = " + getNilaiUTS());
        System.out.println("Nilai UAS = " + getNilaiUAS());
        System.out.println();
        System.out.println("Nilai Akhir = " + HitungNilaiAkhir());
        System.out.println("Status = " + tentukanStatus());
    }
}
