package modull4.models;

import modull4.models.MataKuliah;
import modull4.models.PresensiStaff;
import java.util.ArrayList;

public class MatkulAjar {
    private MataKuliah matkul;
    private ArrayList<PresensiStaff> presensiStaff;

    public MatkulAjar(MataKuliah matkul) {
        this.matkul = matkul;
        this.presensiStaff = new ArrayList<>();
    }

    public MataKuliah getMataKuliah() {
        return matkul;
    }

    public ArrayList<PresensiStaff> getPresensiStaff() {
        return presensiStaff;
    }

    @Override
    public String toString() {
        return "--- MATKUL AJAR --- \nMata kuliah: " + matkul.getNamaMatkul(); 
    }
}
