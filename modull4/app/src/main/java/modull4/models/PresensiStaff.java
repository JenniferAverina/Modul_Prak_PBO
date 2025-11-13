package modull4.models;


public class PresensiStaff extends Presensi {
    private String jam;

    public PresensiStaff(String tanggal, int status, String jam) {
        super(tanggal, status);
        this.jam = jam;
    }

    public String getJam() {
        return jam;
    }

    @Override
    public String toString() {
        return super.toString() + ", Jam: " + jam;
    }
}
