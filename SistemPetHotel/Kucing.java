package SistemPetHotel;

public class Kucing extends DataHewan {
    private String JenisMakanan;
    private String Kebiasaan;

    public Kucing (String NamaHewan, String JenisHewan, String UmurHewan, String RasHewan, String JenisKelamin, double BeratBadan, String JenisMakanan, String Kebiasaan){
        super(NamaHewan, JenisHewan, UmurHewan, RasHewan, JenisKelamin, BeratBadan);

        this.JenisMakanan = JenisMakanan;
        this.Kebiasaan = Kebiasaan;
    }
    public void setJenisMakanan (String JenisMakanan){
        this.JenisMakanan = JenisMakanan;
    }
    public void setKebiasaan (String Kebiasaan){
        this.Kebiasaan = Kebiasaan;
    }
    public String getJenisMakanan(){
        return JenisMakanan;
    }
    public String getKebiasaan(){
        return Kebiasaan;
    }

    @Override 
    public void TampilanHewan(){
        super.TampilanHewan();
        System.out.println("\n==== INFORMASI KHUSUS KUCING ====");
        System.out.println("Jenis Makanan = " + getJenisMakanan());
        System.out.println("Kebiasaan = " + getKebiasaan()); 
        System.out.println("Perawatan = Menyediakan tempat istirahat yang nyaman sesuai dengan kebiasaan");
    }  
}
