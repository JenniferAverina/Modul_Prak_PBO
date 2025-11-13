package modull4.controller;

import modull4.repository.DosenRepository;

public class DosenController {
    DosenRepository dosenRepository;

    public DosenController() {
        this.dosenRepository = new DosenRepository();
    }

    public String calculateTotalJam(String nik) {
        return dosenRepository.getTotalJam(nik);
    }
}
