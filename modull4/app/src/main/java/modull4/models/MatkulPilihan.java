package modull4.models;

public class MatkulPilihan extends MataKuliah{
    private int jmlMinMhs;

    public MatkulPilihan(String kode, int sks, String nama, int jmlMinMhs) {
        super(kode, sks, nama);
        this.jmlMinMhs = jmlMinMhs;
    }

    public int getJmlMinimumMhs() {
        return jmlMinMhs;
    }

     @Override
    public String toString() {
        return "\n--- MATKUL PILIHAN ---" + "\nkode: " + getKode() + "\nSKS: " + getSks()+ "\nnama: " + getNamaMatkul();
    }
}
