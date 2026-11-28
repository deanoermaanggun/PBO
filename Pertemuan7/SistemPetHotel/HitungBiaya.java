package Pertemuan7.SistemPetHotel;

public class HitungBiaya {
    private int HargaPerHari;

    public HitungBiaya(int HargaPerHari) {
        this.HargaPerHari = HargaPerHari;
    }

    public void setHargaPerHari(int HargaPerHari) {
        this.HargaPerHari = HargaPerHari;
    }

    public int getHargaPerHari() {
        return HargaPerHari;
    }

    public int hitungBiaya(int LamaPenitipan) {
        return HargaPerHari * LamaPenitipan;
    }

    public double hitungDiskon(int LamaPenitipan) {
        if (LamaPenitipan >= 7) {
            return hitungBiaya(LamaPenitipan) * 0.10;
        } else {
            return 0;
        }
    }

    public double hitungTotalBiaya(int LamaPenitipan) {
        return hitungBiaya(LamaPenitipan) - hitungDiskon(LamaPenitipan);
    }
}
