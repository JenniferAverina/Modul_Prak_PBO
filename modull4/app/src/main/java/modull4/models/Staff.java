package modull4.models;

import modull4.ForEnum.EnumUserType;

public class Staff extends User {
    private String nik;

    public Staff(EnumUserType type, String nik, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp) {
        super(type, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.nik = nik;
    }

    public String getNik() {
        return nik;
    }

    @Override
    public String getNim() {
        return null;
    }

    @Override
    public String toString() {
        return "\nNIK: " + nik + super.toString();
    }

}
