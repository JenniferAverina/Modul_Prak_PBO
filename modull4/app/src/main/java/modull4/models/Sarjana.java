package modull4.models;

import java.util.ArrayList;

public class Sarjana extends Mahasiswa {
    private ArrayList<MatkulAmbil> matkulAmbil;

    public Sarjana(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp) {
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.matkulAmbil = new ArrayList<>();
    }

    public ArrayList<MatkulAmbil> getMatkulAmbil() {
        return matkulAmbil;
    }

    @Override
    public String toString() {
        String daftarMatkul = "";

        for (MatkulAmbil mk : this.matkulAmbil) {
            daftarMatkul += "\n- " + mk.getMataKuliah().getNamaMatkul();
        }

        return "--- MAHASISWA SARJANA --- \n" + super.toString() + "\nMata Kuliah yang diambil: " + daftarMatkul;
    }
}
