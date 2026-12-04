package QuizPert10;

public class bertelur extends Hewan {
    protected String makanan;
    protected String habitat;

    public bertelur(String nama, int umur){
        super(nama, umur);
    }
    @Override 
    public void BerkembangBiak(){
        System.out.println("Hewan Bertelur");
    }
}

class Ayam extends bertelur{
    public Ayam(String nama, int umur){
        super(nama, umur);

        makanan = "biji bijian";
        habitat = "kandang";
    }
    public void infoAyam(){
        super.infohewan();
        System.out.println("Makanan = " + makanan);
        System.out.println("Habitat = " + habitat);
    }
    @Override 
    public void BerkembangBiak(){
        System.out.println("Ayam berkembang biak dengan cara bertelur");
    }
}

class Burung extends bertelur{
    public Burung(String nama, int umur){
        super(nama, umur);
        makanan = "biji bijian";
        habitat = "pepohonan";
    }
    public void infoBurung(){
        super.infohewan();
        System.out.println("Makanan = " + makanan);
        System.out.println("Habitat = " + habitat);
    }
    @Override 
    public void BerkembangBiak(){
        System.out.println("Burung berkembang biak dengan cara bertelur");
    }
}
