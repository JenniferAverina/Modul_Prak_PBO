package modul4.models;

public class Doktor extends Mahasiswa {
    private String judulDisertasi;
    private double nilaiSidang1;
    private double nilaiSidang2;
    private double nilaiSidang3;

    public Doktor(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat,
            String noTelp, String judulDisertasi, double n1, double n2, double n3) {
        super(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        this.judulDisertasi = judulDisertasi;
        this.nilaiSidang1 = n1;
        this.nilaiSidang2 = n2;
        this.nilaiSidang3 = n3;
    }

    public String getJudulDisertasi() {
        return judulDisertasi;
    }

    public double getNilaiSidang1() {
        return nilaiSidang1;
    }

    public double getNilaiSidang2() {
        return nilaiSidang2;
    }

    public double getNilaiSidang3() {
        return nilaiSidang3;
    }

    @Override
    public String toString() {
        return "--- MAHASISWA DOKTOR ---\n" + super.toString() + "\nJudul Disertasi: " + judulDisertasi + "\nNilai Sidang 1: " + nilaiSidang1 + "\nNilai Sidang 2: " + nilaiSidang2 + "\nNilai Sidang 3: " + nilaiSidang3;
    }
    //super.toString() supaya ngambil toString parentnya (nama dkk biar gausa ngetik 2x)
}
