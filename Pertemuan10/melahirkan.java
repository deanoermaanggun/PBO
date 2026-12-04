package QuizPert10;

public class melahirkan extends Hewan {
    protected String makanan;
    protected String habitat;

    public melahirkan (String nama, int umur){
        super(nama,umur);
    }
    @Override 
    protected void BerkembangBiak(){
        System.out.println("Hewan Melahirkan");
    }
}
 class Sapi extends melahirkan {
    public Sapi(String nama, int umur){
        super(nama, umur);

        makanan = "Rumput";
        habitat = "peternakan";
    }

    public void infoSapi(){
        super.infohewan();
        System.out.println("Makanan = " + makanan);
        System.out.println("Habitat = " + habitat);
    }
    @Override 
    protected void BerkembangBiak(){
        System.out.println("Sapi berkembang biak dengan cara melahirkan");
    }
 }

 class Kucing extends melahirkan{
    public Kucing(String nama, int umur){
        super(nama, umur);

        makanan = "ikan";
        habitat = "rumah";
    }
    public void infoKucing(){
        super.infohewan();
        System.out.println("Makanan = " + makanan);
        System.out.println("Habitat = " + habitat);
    }
    @Override 
    public void BerkembangBiak(){
        System.out.println("Kucing berkembang biak dengan cara melahirkan");
    }
 }