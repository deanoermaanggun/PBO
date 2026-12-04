package QuizPert10;

public class Hewan {
    private String nama;
    private String berkembangbiak;
    private int umur;

    public Hewan (String nama, int umur){
        this.nama = nama;
        this.umur = umur;
    }

    public void setnama(String nama){
        this.nama = nama;
    }

    public void setberkembangbiak(String berkembangbiak){
        this.berkembangbiak = berkembangbiak;
    }

    public void setumur(int umur){
        this.umur = umur;
    }

    public String getnama(){
        return nama;
    }

    public String getberkembangbiak(){
        return berkembangbiak;
    }
    public int getumur(){
        return umur;
    }

    public void infohewan(){
        System.out.println("Nama Hewan = " + getnama());
        System.out.println("Umur Hewan = " + getumur());

    }

    protected void BerkembangBiak(){
        System.out.println("berkembang biak");
    }

}
