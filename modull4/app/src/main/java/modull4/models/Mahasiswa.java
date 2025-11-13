package modull4.models;

import modull4.ForEnum.EnumUserType;

public class Mahasiswa extends User {
    private String nim;
    private String kodeJurusan;

    public Mahasiswa(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir,
            String alamat, String noTelp) {
        super(EnumUserType.MAHASISWA, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.nim = nim;
        this.kodeJurusan = kodeJurusan;
    }

    @Override
    public String getNim() {
        return this.nim;
    }

    public String getKodeJurusan() {
        return kodeJurusan;
    }

}
