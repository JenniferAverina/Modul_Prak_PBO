package modull4.controller;

import java.util.ArrayList;

import modull4.models.Mahasiswa;
import modull4.models.User;
import modull4.repository.MahasiswaRepository;
import modull4.repository.UserRepository;

public class MahasiswaController {
    MahasiswaRepository mahasiswaRepository;

    public MahasiswaController() {
        this.mahasiswaRepository = new MahasiswaRepository();
    }

    public String calculateNA(String nim, String kodeMK) { //s1 s2
        return mahasiswaRepository.getCalculateNARepo(nim, kodeMK);
    }

    public String calculateNA(String nim) { //s3
        return mahasiswaRepository.getCalculateNARepo(nim);
    }

    public String calculateRataRataNA(String kodeMK) {
        return mahasiswaRepository.getCalculateAvgNARepo(kodeMK);
    }

    public String calculateMhsTdkLulus(String kodeMK) {
        return mahasiswaRepository.getCalculateMhsTdkLulus(kodeMK);
    }

    public String getMKAmbil(String nim) {
        return mahasiswaRepository.getMatkulAmbil(nim);
    }
}
