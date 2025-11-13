package modull4.models;

public class Jurusan {
    private String kode;
    private String nama;

    public Jurusan(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    public String getKode() {
        return kode;
    }

    public String getNamaJurusan() {
        return nama;
    }

    @Override
    public String toString() {
        return "--- JURUSAN ---" + "\nkode: " + kode + "\n nama: " + nama;
    }

}
