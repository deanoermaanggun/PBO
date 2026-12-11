package SistemPetHotel;

public class DataHewan{
    private String NamaHewan;
    private String JenisHewan;
    private String UmurHewan;
    private String RasHewan;
    private String JenisKelamin;
    private double BeratBadan;

    public DataHewan (String NamaHewan, String JenisHewan, String UmurHewan, String RasHewan, String JenisKelamin, double BeratBadan){
        this.NamaHewan = NamaHewan;
        this.JenisHewan = JenisHewan;
        this.UmurHewan = UmurHewan;
        this.RasHewan = RasHewan;
        this.JenisKelamin = JenisKelamin;
        this.BeratBadan = BeratBadan;
    }
    
    public void setNamaHewan(String NamaHewan){
        this.NamaHewan = NamaHewan;
    }
    public void setJenisHewan(String JenisHewan){
        this.JenisHewan = JenisHewan;
    }
    public void setUmurHewan(String UmurHewan){
        this.UmurHewan = UmurHewan;
    }
    public void setRasHewan(String RasHewan){
        this.RasHewan = RasHewan;
    }
    public void setJenisKelamin (String JenisKelamin){
        this.JenisKelamin = JenisKelamin;
    }
    public void setBeratBadan (double BeratBadan){
        this.BeratBadan = BeratBadan;
    }
    public String getNamaHewan(){
        return NamaHewan;
    }
    public String getJenisHewan(){
        return JenisHewan;
    }
    public String getUmurHewan(){
        return UmurHewan;
    }
    public String getRasHewan(){
        return RasHewan;
    }
    public String getJenisKelamin(){
        return JenisKelamin;
    }
    public double getBeratBadan(){
        return BeratBadan;
    }

    protected void TampilanHewan(){
        System.out.println();
        System.out.println("====DATA HEWAN====");
        System.out.println("Nama Hewan: " + getNamaHewan());
        System.out.println("Jenis Hewan: " + getJenisHewan());
        System.out.println("Umur Hewan: " + getUmurHewan());
        System.out.println("Ras Hewan = " + getRasHewan());
        System.out.println("Jenis Kelamin = " + getJenisKelamin());
        System.out.println("Berat Badan = " + getBeratBadan() + " Kg");
    }
}