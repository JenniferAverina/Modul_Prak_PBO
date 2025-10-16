package modul4.models;

import modul4.ForEnum.EnumStatus;

public abstract class Presensi {
    private String tanggal;
    private EnumStatus status;

    public Presensi(String tanggal, EnumStatus status) {
        this.tanggal = tanggal;
        this.status = status;
    }

    public String getTangal() {
        return tanggal;
    }

    public EnumStatus getStatus() {
        return status;
    }

   @Override
    public String toString() {
        return "Tanggal: " + tanggal + ", Status: " + status;
    }

}
