package repository;

import java.util.ArrayList;
import java.util.List;

import models.*;

public class MataKuliahRepository {
    private List<MataKuliah> mataKuliahs;
    private List<MatkulAmbil> matkulAmbils;
    private List<MatkulAjar> matkulAjars;

    public MataKuliahRepository() {
        this.mataKuliahs = new ArrayList<>();
        this.matkulAmbils = new ArrayList<>();
    }

    public double calculateNA(String nim, String kodeMK) {
        MatkulAmbil matkulAmbil = findMatkulAmbil(nim, kodeMK);
        if (matkulAmbil == null) {
            return -1.0; // MatkulAmbil not found
        }

        Mahasiswa mahasiswa = matkulAmbil.getMahasiswa();
        double n1, n2, n3;
        if (mahasiswa.getClass().getSimpleName().equals("Doktor")) {
            n1 = matkulAmbil.getNilaiSidang1();
            n2 = matkulAmbil.getNilaiSidang2();
            n3 = matkulAmbil.getNilaiSidang3();
        } else { // Magister & Sarjana
            n1 = matkulAmbil.getN1();
            n2 = matkulAmbil.getN2();
            n3 = matkulAmbil.getN3();

        }
        return (n1 + n2 + n3) / 3;
    }

    public double getNilaiAkhir(String nim, String kodeMK) {
        User mahasiswa = findMahasiswaByNIM(nim);
        if (mahasiswa == null) {
            return -1;
        }

        MatkulAmbil matkul = findMatkulAmbil(mahasiswa, kodeMK);
        if (matkul == null) {
            return -1;
        }

        return calculateNA(nim, matkul);
    }

    private MatkulAmbil findMatkulAmbil(String nim, String kodeMK) {
        for (MatkulAmbil mk : matkulAmbils) {
            if (mk.getMahasiswa().getNim().equals(nim) &&
                    mk.getMataKuliah().getKode().equals(kodeMK)) {
                return mk;
            }
        }
        return null;
    }

    private double getRataRataNilaiAkhir(String kodeMK) {
        matkulAmbils = findMatkulAmbilByKode(kodeMK);
        if (mataKuliahs.isEmpty()) {
            return -1; // No MatkulAmbil found for the given kodeMK
        }

        double totalNA = 0;
        for (MatkulAmbil matkul : mataKuliahs) {
            totalNA += calculateNA(nim, kodeMK);
        }
    }

    private List<MatkulAmbil> findMatkulAmbilByKode(String kodeMK) {
        List<MatkulAmbil> result = new ArrayList<>();
        for (MatkulAmbil matkul : matkulAmbils) {
            if (matkul.getMataKuliah().getKode().equals(kodeMK)) {
                result.add(matkul);
            }
        }
        return result;
    }

    public List<String> getMatkulAmbilByNIM(String nim) {
        List<String> result = new ArrayList<>();
        User mahasiswa = findMahasiswaByNIM(nim);
        if (mahasiswa == null) {
            return result;
        }

        for (MatkulAmbil matkul : matkulAmbils) {
            if (matkul.getMahasiswa().equals(mahasiswa)) {
                String info = matkul.getMataKuliah().getNama() +
                        " (Total Presensi: " + matkul.getTotalPresensi() + ")";
                result.add(info);
            }
        }
        return result;
    }
}
