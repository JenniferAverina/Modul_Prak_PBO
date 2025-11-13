package modull4.models;

import java.util.ArrayList;

public class Magister extends Mahasiswa{
    private ArrayList<MatkulAmbil> matkulAmbil;
    private String judulTesis;

    public Magister(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp, String judulTesis) {
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.matkulAmbil = new ArrayList<>();
        this.judulTesis = judulTesis;
    }

    public ArrayList<MatkulAmbil> getMatkulAmbil() {
        return matkulAmbil;
    }

    public String getJudulTesis() {
        return judulTesis;
    }

    @Override
    public String toString() {
        String daftarMatkul = "";

        for (MatkulAmbil mk : this.matkulAmbil) {
            daftarMatkul += "\n- " + mk.getMataKuliah().getNamaMatkul();
        }

        return "--- MAHASISWA MAGISTER --- \n" + super.toString() + "\nJudul Tesis: " + judulTesis + "\nMata Kuliah yang diambil: " + daftarMatkul ; 
    }
}
