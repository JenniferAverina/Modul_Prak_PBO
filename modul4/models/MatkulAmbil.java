package modul4.models;

import java.util.ArrayList;

public class MatkulAmbil {
    private MataKuliah matkul;
    private ArrayList<Presensi> presensi;
    private double n1, n2, n3;

    public MatkulAmbil(MataKuliah matkul, double n1, double n2, double n3) {
        this.matkul = matkul;
        this.presensi = new ArrayList<>();
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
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

    @Override
    public String toString() {
        return "--- MATKUL AMBIL --- \nmata kuliah:" + matkul.getNamaMatkul() + "\n N1: " + n1 + "\nN2: " + n2 + "\nN3: " + n3;
    }

}
