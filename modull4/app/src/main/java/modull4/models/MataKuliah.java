package modull4.models;

public class MataKuliah {
    private String kode;
    private int sks;
    private String nama;

    public MataKuliah(String kode, int sks, String nama) {
        this.kode = kode;
        this.sks = sks;
        this.nama = nama;
    }

    public String getKode() {
        return kode;
    }

    public int getSks() {
        return sks;
    }

    public String getNamaMatkul() {
        return nama;
    }

    @Override
    public String toString() {
        return "\nkode: " + kode + "\nsks: " + sks + "\nnama: " + nama;
    }
}
