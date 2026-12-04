package Pertemuan8.Quiz1;

class Employe {
    String Nama;
    int Umur;
    String Alamat;
    int salary = 8000000;
}
class Lecturer extends Employe{
    int benefits = 5000000;
}
class Manajer extends Employe{
    int bonus = 6000000;
}
class Main{
    public static void main(String[] args) {
        Lecturer LTR = new Lecturer();
        Manajer MNJ = new Manajer();

        LTR.Nama = "Surya";
        LTR.Umur = 35;
        LTR.Alamat = "Jakarta Timur";

        MNJ.Nama = "Danar";
        MNJ.Umur = 30;
        MNJ.Alamat = "Jakarta Selatan";

        System.out.println("===Lecturer===");
        System.out.println("Nama = " + LTR.Nama);
        System.out.println("Umur = " + LTR.Umur);
        System.out.println("Alamat = " + LTR.Alamat);
        System.out.println("Salary = " + LTR.salary);
        System.out.println("Bonus = " + LTR.benefits);
        int jumlah1 = LTR.salary + LTR.benefits;
        System.out.println("Jumlah gaji = " + jumlah1);

        System.out.println("===Manajer===");
        System.out.println("Nama = " + MNJ.Nama);
        System.out.println("Umur = " + MNJ.Umur);
        System.out.println("Alamat = " + MNJ.Alamat);
        System.out.println("Salary = " + MNJ.salary);
        System.out.println("Bonus = " + MNJ.bonus);
        int jumlah2 = MNJ.salary + MNJ.bonus;
        System.out.println("Jumlah Gaji = " + jumlah2);
    }
}
