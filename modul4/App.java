package modul4;

import modul4.models.*;
import modul4.ForEnum.EnumStatus;

public class App {

    public static void main(String[] args) {

        Jurusan IF = new Jurusan("IF", "Teknik Informatika");
        MataKuliah pbo = new MataKuliah("IF-101", 3, "Pemrograman Berorientasi Objek");
        MataKuliah basisData = new MataKuliah("IF-102", 3, "Basis Data");
        MataKuliah web = new MataKuliah("IF-P01", 2, "Pengembangan Web Lanjut");
        MatkulPilihan literasiKeuangan = new MatkulPilihan("MG-101", 3, "Literasi Keuangan", 20);

        // Dosen Tetap
        DosenTetap dosenTetap = new DosenTetap("112233", "Dr. Budi Santoso", "Jakarta", "15-05-1980",
                "Jl. Cendana No. 1", "08123456789", "Informatika", 8500000);
        dosenTetap.getMatkulAjar().add(new MatkulAjar(pbo));

        // Dosen Honorer
        DosenHonorer dosenHonorer = new DosenHonorer("445566", "Rina Wijaya, M.Kom.", "Bandung", "20-08-1985",
                "Jl. Melati No. 2", "08112233445", "Informatika", 150000);
        dosenHonorer.getMatkulAjar().add(new MatkulAjar(basisData));
        dosenHonorer.getMatkulAjar().add(new MatkulAjar(web));

        // Karyawan
        Karyawan karyawan = new Karyawan("998877", "Ahmad Fauzi", "Jl. Diponegoro No. 3", "Semarang", "12-12-1990",
                "08998877665", 5000000);
        karyawan.getPresensiStaff().add(new PresensiStaff("11-10-2025", EnumStatus.HADIR, "08:05"));
        karyawan.getPresensiStaff().add(new PresensiStaff("10-08-2025", EnumStatus.HADIR, "07:30"));
        karyawan.getPresensiStaff().add(new PresensiStaff("10-10-2025", EnumStatus.ALPHA, "-"));

        // Mahasiswa Sarjana
        Sarjana sarjana = new Sarjana("1121001", "IF", "Cindy", "Surabaya", "10-02-2003", "Jl. Merdeka No. 10",
                "08567891234");
        sarjana.getMatkulAmbil().add(new MatkulAmbil(pbo, 85.5, 90.0, 88.0));

        // Mahasiswa Magister
        Magister magister = new Magister("2122005", "IF", "Doni Hermawan", "Yogyakarta", "01-01-2000",
                "Jl. Pahlawan No. 5", "08789012345", "Analisis Big Data");
        magister.getMatkulAmbil().add(new MatkulAmbil(web, 92.0, 95.0, 93.5));

        // Mahasiswa Doktor
        Doktor doktor = new Doktor("3123007", "IF", "Eka Putri", "Medan", "05-06-1995", "Jl. Sudirman No. 25",
                "08212345678", "AI untuk Robotika Medis", 95.0, 98.5, 96.0);

        System.out.println("===========================================");
        System.out.println("======= VERIFIKASI DATA SISTEM SIA ========");
        System.out.println("===========================================\n");

        System.out.println("Mata Kuliah tersedia: ");
        System.out.println(pbo);
        System.out.println(basisData);
        System.out.println(web);
        System.out.println(literasiKeuangan + " (min. 20 mahasiswa)");
        System.out.println("-------------------------------------\n");

        System.out.println(dosenTetap);
        System.out.println("Total Gaji: Rp " + dosenTetap.calculatePayment());
        System.out.println("-------------------------------------\n");

        System.out.println(dosenHonorer);
        System.out.println("Total Honor: Rp " + dosenHonorer.calculatePayment());
        System.out.println("-------------------------------------\n");

        System.out.println(karyawan);
        System.out.println("Total Gaji: Rp " + karyawan.calculatePayment());
        System.out.println("-------------------------------------\n");

        System.out.println(sarjana);
        System.out.println("-------------------------------------\n");

        System.out.println(magister);
        System.out.println("-------------------------------------\n");

        System.out.println(doktor);
        System.out.println("-------------------------------------\n");
    }
}