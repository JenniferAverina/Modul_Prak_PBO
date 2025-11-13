package modull4.models;

import modull4.ForEnum.EnumUserType;

public abstract class User {
    private String nama;
    private String tempatLahir;
    private String tanggalLahir;
    private String alamat;
    private String noTelp;
    private EnumUserType type;

    public User(EnumUserType type, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp) {
        this.type = type;
        this.nama = nama;
        this.tempatLahir = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.alamat = alamat;
        this.noTelp = noTelp;
    }

    public EnumUserType getType() {
        return type;
    }
    
    public String getNama() {
        return nama;
    }

    public String getTempatLahir() {
        return tempatLahir;
    }

    public String getTanggalLahir() {
        return tanggalLahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public abstract String getNim();

    String getTempatTanggalLahir() { // buat nyatuin ttlnya krn kl disatuin di atas susah nyarinya nanti
        return tempatLahir + ", " + tanggalLahir;
    }

    public String toString() {
        return "\nNama: " + nama + "\nAlamat: " + alamat + "\nTTL: " + getTempatTanggalLahir() + "\nTelepon: " + noTelp;
    }
}
