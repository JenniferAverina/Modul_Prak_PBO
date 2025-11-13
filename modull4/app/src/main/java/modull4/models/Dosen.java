package modull4.models;

import java.util.ArrayList;

import modull4.ForEnum.EnumUserType;


public abstract class Dosen extends Staff {
    private String departemen;
    private ArrayList<MatkulAjar> matkulAjar;

    public Dosen(EnumUserType type, String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String noTelp, String departemen) {
        super(type, nik, nama, alamat, tempatLahir, tanggalLahir, noTelp);
        this.departemen = departemen;
        this.matkulAjar = new ArrayList<>();
    }

    public String getDepartemen() {
        return departemen;
    }

    public ArrayList<MatkulAjar> getMatkulAjar() {
        return matkulAjar;
    }

    @Override
    public String toString() {
        String daftarMkAjar = "";

        for (MatkulAjar mkAjar : this.matkulAjar) {
            daftarMkAjar += "\n- " + mkAjar.getMataKuliah().getNamaMatkul();
        }

        return super.toString() + "\nDepartmen: " + departemen + "\nList Mata Kuliah diajar: " + daftarMkAjar;
    }
}
