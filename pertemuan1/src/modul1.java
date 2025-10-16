import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

class Jurusan {
    String kode;
    String nama;
    ArrayList<MataKuliah> MataKuliah = new ArrayList<>();
}

class Mahasiswa {
    String nim;
    String nama;
    Jurusan jurusan;
    Map<MataKuliah, Integer> indeksNilai = new HashMap<>();
}

class MataKuliah {
    String kode;
    String nama;
    int sks;
}

public class modul1 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Jurusan> daftarJurusan = new ArrayList<>();
    static ArrayList<MataKuliah> daftarMK = new ArrayList<>();
    static ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public static void dummyJurusan() {
        Jurusan jurusan1 = new Jurusan();
        jurusan1.nama = "Informatika";
        jurusan1.kode = "11";

        daftarJurusan.add(jurusan1);

        Jurusan jurusan2 = new Jurusan();
        jurusan2.nama = "DKV";
        jurusan2.kode = "32";

        daftarJurusan.add(jurusan2);

        Jurusan jurusan3 = new Jurusan();
        jurusan3.nama = "Management";
        jurusan3.kode = "22";

        daftarJurusan.add(jurusan3);
    }

    public static void tampilkanJurusan() {
        for (Jurusan jurusan : daftarJurusan) {
            System.out.println(jurusan.kode + " - " + jurusan.nama);
        }
    }

    public static void addJurusan() {
        sc.nextLine();
        System.out.println("masukkan nama jurusan: ");
        String nama = sc.nextLine();

        System.out.println("masukkan kode jurusan: ");
        String kode = sc.nextLine();

        Jurusan newJurusan = new Jurusan();
        newJurusan.nama = nama;
        newJurusan.kode = kode;

        daftarJurusan.add(newJurusan);
        System.out.println("jurusan dengan nama " + nama + " dan kode " + kode + " berhasil ditambahkan!");
    }

    public static int findJurusan(String kode) {
        int i = 0;
        for (Jurusan jurusan : daftarJurusan) {
            if (jurusan.kode.equalsIgnoreCase(kode)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void removeJurusan() {
        sc.nextLine();
        System.out.println("masukkan kode jurusan yang ingin dihapus: ");
        String kodeHapus = sc.nextLine();

        int cari = findJurusan(kodeHapus);
        if (cari == -1) {
            System.out.println("jurusan dengan kode ini tidak ditemukan");
        } else {
            daftarJurusan.remove(cari);
            System.out.println("jurusan dengan kode " + kodeHapus + " berhasil dihapus!");
        }
    }

    public static void dummyMK() {
        MataKuliah MK1 = new MataKuliah();
        MK1.nama = "PBO";
        MK1.kode = "1";
        MK1.sks = 3;

        daftarMK.add(MK1);

        MataKuliah MK2 = new MataKuliah();
        MK2.nama = "AI";
        MK2.kode = "2";
        MK2.sks = 4;

        daftarMK.add(MK2);

        MataKuliah MK3 = new MataKuliah();
        MK3.nama = "Design";
        MK3.kode = "3";
        MK3.sks = 2;

        daftarMK.add(MK3);
    }

    public static void tampilkanMK() {
        for (MataKuliah mk : daftarMK) {
            System.out.println(mk.kode + " - " + mk.nama);
        }
    }

    public static int findMK(String kode) {
        int i = 0;
        for (MataKuliah mk : daftarMK) {
            if (mk.kode.equalsIgnoreCase(kode)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void removeMK() {
        sc.nextLine();
        System.out.println("masukkan kode mata kuliah yang ingin dihapus: ");
        String kodeHapus = sc.nextLine();

        int cari = findMK(kodeHapus);
        if (cari == -1) {
            System.out.println("mata kuliah dengan kode ini tidak ditemukan");
        } else {
            daftarMK.remove(cari);
            System.out.println("mata kuliah dengan kode " + kodeHapus + " berhasil dihapus!");
        }
    }

    public static void addMK() {
        sc.nextLine();
        System.out.println("masukkan nama mata kuliah: ");
        String nama = sc.nextLine();

        System.out.println("masukkan kode mata kuliah: ");
        String kode = sc.nextLine();

        MataKuliah newMK = new MataKuliah();
        newMK.nama = nama;
        newMK.kode = kode;

        daftarMK.add(newMK);
    }

    public static void addMKtoJurusan() {
        sc.nextLine();
        System.out.println("masukkan kode matkul yang ingin dipindahkan: ");
        String kodeMatkul = sc.nextLine();

        int cariMK = findMK(kodeMatkul);
        if (cariMK == -1) {
            System.out.println("Matkul dengan kode ini tidak ditemukan");
            return;
        }
        System.out.println("masukkan kode jurusan tujuan: ");
        String kodeJurusan = sc.nextLine();
        int cariJurusan = findJurusan(kodeJurusan);
        if (cariJurusan == -1) {
            System.out.println("jurusan dengan kode ini tidak ditemukan");
            return;
        }

        daftarJurusan.get(cariJurusan).MataKuliah.add(daftarMK.get(cariMK));
        System.out.println("matkul dengan kode " + kodeMatkul + " berhasil dipindahkan ke kode jurusan " + kodeJurusan);
    }

    public static void dummyMahasiswa() {
        int idxInformatika = findJurusan("11");
        int idxDKV = findJurusan("32");
        int idxManagement = findJurusan("22");

        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.nama = "Jennie";
        mhs1.nim = "1124018";
        mhs1.jurusan = daftarJurusan.get(idxInformatika);

        daftarMahasiswa.add(mhs1);

        Mahasiswa mhs2 = new Mahasiswa();
        mhs2.nama = "Thasya";
        mhs2.nim = "1224038";
        mhs2.jurusan = daftarJurusan.get(idxManagement);

        daftarMahasiswa.add(mhs2);

        Mahasiswa mhs3 = new Mahasiswa();
        mhs3.nama = "Joseph";
        mhs3.nim = "3225035";
        mhs3.jurusan = daftarJurusan.get(idxDKV);

        daftarMahasiswa.add(mhs3);
    }

    public static void tampilkanMahasiswa() {
        for (Mahasiswa mhs : daftarMahasiswa) {
            System.out.println(mhs.nim + " - " + mhs.nama + " - " + mhs.jurusan.nama);
        }
    }

    public static void addMahasiswa() {
        sc.nextLine();
        System.out.println("masukkan NIM: ");
        String nim = sc.nextLine();

        System.out.println("masukkan Nama: ");
        String nama = sc.nextLine();

        System.out.println("masukkan Kode Jurusan: ");
        String kodeJurusan = sc.nextLine();
        int cariJurusan = findJurusan(kodeJurusan);
        if (cariJurusan == -1) {
            System.out.println("Jurusan dengan kode " + kodeJurusan + " tidak ditemukan!");
            return;
        }

        Mahasiswa newMhs = new Mahasiswa();
        newMhs.nim = nim;
        newMhs.nama = nama;
        newMhs.jurusan = daftarJurusan.get(cariJurusan);

        daftarMahasiswa.add(newMhs);
        System.out.println("Mahasiswa dengan nim " + nim + ", nama " + nama + " dan kode jurusan " + kodeJurusan
                + " berhasil ditambahkan!");
    }

    public static int findMhs(String nim) {
        int i = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.nim.equalsIgnoreCase(nim)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void infoMhs() {
        sc.nextLine();
        System.out.println("Masukkan NIM mahasiswa: ");
        String nim = sc.nextLine();

        Mahasiswa cariMahasiswa = daftarMahasiswa.get(findMhs(nim));
        System.out.println("NIM: " + cariMahasiswa.nim);
        System.out.println("Nama: " + cariMahasiswa.nama);
        System.out.println("Jurusan: " + cariMahasiswa.jurusan.nama);
    }

    public static void nilaiMK() {
        sc.nextLine();
        System.out.println("masukkan NIM mahasiswa: ");
        String nim = sc.nextLine();

        int cariMahasiswa = findMhs(nim);
        if (cariMahasiswa == -1) {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan");
            return;
        }

        Mahasiswa mhs = daftarMahasiswa.get(cariMahasiswa);

        for (MataKuliah mk : mhs.jurusan.MataKuliah) {
            System.out.println(mk.kode + " - " + mk.nama + " (" + mk.sks + " SKS)");
        }
        System.out.println("Masukkan kode MK yang ingin dinilai: ");
        String kodeMK = sc.nextLine();

        MataKuliah mkDipilih = null;
        for (MataKuliah mk : mhs.jurusan.MataKuliah) {
            if (mk.kode.equalsIgnoreCase(kodeMK)) {
                mkDipilih = mk;
                break;
            }
        }

        System.out.println("Masukkan nilai: ");
        int nilai = sc.nextInt();
        sc.nextLine();

        mhs.indeksNilai.put(mkDipilih, nilai);
        System.out.println("Nilai berhasil diberikan kepada " + mhs.nama + " untuk mata kuliah " + mkDipilih.nama
                + " dengan nilai: " + nilai);
    }

    public static void hitungIP() {
        sc.nextLine();
        System.out.println("Masukkan NIM mahasiswa: ");
        String nim = sc.nextLine();

        int cariMhs = findMhs(nim);
        if (cariMhs == -1) {
            System.out.println("mahasiswa dengan NIM " + nim + " tidak ditemukan");
            return;
        }

        Mahasiswa mhs = daftarMahasiswa.get(cariMhs);

        double totalSKS = 0;
        double totalBobot = 0;

        for (Map.Entry<MataKuliah, Integer> entry : mhs.indeksNilai.entrySet()) {
            MataKuliah mk = entry.getKey();
            int angka = entry.getValue();
            double bobot;

            if (angka >= 80) {
                bobot = 4;
            } else if (angka >= 70) {
                bobot = 3;
            } else if (angka >= 60) {
                bobot = 2;
            } else if (angka >= 50) {
                bobot = 1;
            } else {
                bobot = 0;
            }

            totalBobot += bobot * mk.sks;
            totalSKS += mk.sks;
        }
        double ip = totalBobot / totalSKS;
        System.out.println("Nama mahasiswa: " + mhs.nama);
        System.out.println("NIM: " + mhs.nim);
        System.out.println("IP: " + ip);
    }

    public static void menu() {
        System.out.println("1. Input Jurusan");
        System.out.println("2. Lihat Daftar Jurusan");
        System.out.println("3. Hapus Jurusan");
        System.out.println("4. Lihat Daftar Mata Kuliah");
        System.out.println("5. Hapus Mata Kuliah");
        System.out.println("6. Tambahkan Mata Kuliah");
        System.out.println("7. Pindahkan Matkul ke Jurusan");
        System.out.println("8. Cek Daftar Jurusan + Matkul");
        System.out.println("9. Input Mahasiswa");
        System.out.println("10. List Mahasiswa");
        System.out.println("11. Info Mahasiswa");
        System.out.println("12. Penilaian");
        System.out.println("13. IP mahasiswa");
        System.out.print("pilih menu : ");
        int menu = sc.nextInt();

        while (menu != 14) {
            switch (menu) {
                case 1:
                    addJurusan();
                    break;
                case 2:
                    tampilkanJurusan();
                    break;
                case 3:
                    removeJurusan();
                    break;
                case 4:
                    tampilkanMK();
                    break;
                case 5:
                    removeMK();
                    break;
                case 6:
                    addMK();
                    break;
                case 7:
                    addMKtoJurusan();
                    break;
                case 8:
                    for (Jurusan jurusan : daftarJurusan) {
                        System.out.println("Jurusan: " + jurusan.kode + " - " + jurusan.nama);
                        if (jurusan.MataKuliah.isEmpty()) {
                            System.out.println("  Belum ada mata kuliah.");
                        } else {
                            System.out.println("  Mata Kuliah:");
                            for (MataKuliah mk : jurusan.MataKuliah) {
                                System.out.println("    " + mk.kode + " - " + mk.nama);
                            }
                        }
                        System.out.println();
                    }
                    break;
                case 9:
                    addMahasiswa();
                    break;
                case 10:
                    tampilkanMahasiswa();
                    break;
                case 11:
                    infoMhs();
                    break;
                case 12:
                    nilaiMK();
                    break;
                case 13:
                    hitungIP();
                    break;
                default:
                    break;
            }

            System.out.println();
            System.out.println("1. Input Jurusan");
            System.out.println("2. Lihat Daftar Jurusan");
            System.out.println("3. Hapus Jurusan");
            System.out.println("4. Lihat Daftar Mata Kuliah");
            System.out.println("5. Hapus Mata Kuliah");
            System.out.println("6. Tambahkan Mata Kuliah");
            System.out.println("7. Pindahkan Matkul ke Jurusan");
            System.out.println("8. Cek Daftar Jurusan + Matkul");
            System.out.println("9. Input Mahasiswa");
            System.out.println("10. List Mahasiswa");
            System.out.println("11. Info Mahasiswa");
            System.out.println("12. Penilaian");
            System.out.println("13. IP mahasiswa");
            System.out.print("pilih menu : ");
            menu = sc.nextInt();
        }
    }

    public static void main(String[] args) {
        dummyJurusan();
        dummyMahasiswa();
        dummyMK();
        menu();
    }
}