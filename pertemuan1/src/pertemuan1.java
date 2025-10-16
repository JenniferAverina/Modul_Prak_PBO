public class pertemuan1 {
    public static double hitungNA(int jumlahAlpha, double nilaiAkhir) {
        double hasil;
        if(jumlahAlpha > 2) {
            int alphaPotong = jumlahAlpha - 2;
            hasil = (nilaiAkhir - (alphaPotong * 5));
            return hasil;
        } else {
            return nilaiAkhir;
        }
    }

    public static void main(String[] args) {
        System.out.println("nilai akhir: " + hitungNA(5, 80));
        System.out.println("nilai akhir: " + hitungNA(2, 80));
        System.out.println("nilai akhir: " + hitungNA(3, 80));
    }
}
