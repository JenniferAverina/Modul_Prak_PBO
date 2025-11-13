package modull4.models;

import java.util.ArrayList;

public class MatkulAmbil {
    private Mahasiswa mahasiswa;
    private MataKuliah matkul;
    private ArrayList<Presensi> presensi;
    private double n1, n2, n3;
    private double nilaiSidang1;
    private double nilaiSidang2;
    private double nilaiSidang3;

    public MatkulAmbil(Mahasiswa mahasiswa, MataKuliah matkul, double n1, double n2, double n3) {
        this.matkul = matkul;
        this.mahasiswa = mahasiswa;
        this.presensi = new ArrayList<>();
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.nilaiSidang1 = n1;
        this.nilaiSidang2 = n2;
        this.nilaiSidang3 = n3;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }
    
    public MataKuliah getMataKuliah() {
        return matkul;
    }

    public ArrayList<Presensi> getPresensi() {
        return presensi;
    }

    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    public double getN3() {
        return n3;
    }

    public double getNilaiSidang1() {
        return nilaiSidang1;
    }

    public double getNilaiSidang2() {
        return nilaiSidang2;
    }

    public double getNilaiSidang3() {
        return nilaiSidang3;
    }

    @Override
    public String toString() {
        return "--- MATKUL AMBIL --- \nmata kuliah:" + matkul.getNamaMatkul() + "\n N1: " + n1 + "\nN2: " + n2
                + "\nN3: " + n3;
    }

}
