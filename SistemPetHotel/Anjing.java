package SistemPetHotel;

public class Anjing extends DataHewan {
    private String JenisMakanan;
    private String TingkatAktivitas;

    public Anjing (String NamaHewan, String JenisHewan, String UmurHewan, String RasHewan, String JenisKelamin, double BeratBadan, String JenisMakanan, String TingkatAktivitas){
        super(NamaHewan, JenisHewan, UmurHewan, RasHewan, JenisKelamin, BeratBadan);

        this.JenisMakanan = JenisMakanan;
        this.TingkatAktivitas = TingkatAktivitas;
    }
    public void setJenisMakanan(String JenisMakanan){
        this.JenisMakanan = JenisMakanan;
    }
    public void setTingkatAktivitas (String Kebiasaan){
        this.TingkatAktivitas = Kebiasaan;
    }
    public String getJenisMakanan(){
        return JenisMakanan;
    }
    public String getTingkatAktivitas(){
        return TingkatAktivitas;
    }

    @Override 
    public void TampilanHewan(){
        super.TampilanHewan();
        System.out.println("\n=== INFORMASI KHUSUS ANJING ===");
        System.out.println("Jenis Makanan = " + getJenisMakanan());
        System.out.println("Tingkat Aktivitas = " + getTingkatAktivitas());
        System.out.println("Perawatan = Menyediakan waktu untuk aktivitas fisik");
    }
}
