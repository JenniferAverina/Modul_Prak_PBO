package modull4.controller;

import modull4.repository.KaryawanRepository;

public class StaffController {
    KaryawanRepository karyawanRepository;

    public StaffController() {
        this.karyawanRepository = new KaryawanRepository();
    }

    public double calculateGaji(String nik) {
        return karyawanRepository.getGaji(nik);
    }
}
