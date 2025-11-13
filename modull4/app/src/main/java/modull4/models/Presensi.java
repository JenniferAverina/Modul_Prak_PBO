package modull4.models;


public abstract class Presensi {
    private String tanggal;
    private int status;

    public Presensi(String tanggal, int status) {
        this.tanggal = tanggal;
        this.status = status;
    }

    public String getTangal() {
        return tanggal;
    }

    public int getStatus() {
        return status;
    }

   @Override
    public String toString() {
        return "Tanggal: " + tanggal + ", Status: " + status;
    }

}
