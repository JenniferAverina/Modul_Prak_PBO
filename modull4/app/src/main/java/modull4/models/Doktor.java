package modull4.models;

public class Doktor extends Mahasiswa {
    private String judulDisertasi;
    

    public Doktor(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat,
            String noTelp, String judulDisertasi, double n1, double n2, double n3) {
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.judulDisertasi = judulDisertasi;
       
    }

    public String getJudulDisertasi() {
        return judulDisertasi;
    }

    
    @Override
    public String toString() {
        return "--- MAHASISWA DOKTOR ---\n" + super.toString() + "\nJudul Disertasi: " + judulDisertasi;
    }
    //super.toString() supaya ngambil toString parentnya (nama dkk biar gausa ngetik 2x)
}
