package modull4.view;

import modull4.controller.DosenController;
import modull4.controller.MahasiswaController;
import modull4.controller.StaffController;
import modull4.controller.UserController;
import modull4.models.Dosen;
import modull4.models.Staff;
import modull4.models.User;
import modull4.util.CLIUtil;

public class MenuView {
    UserController userController = new UserController();
    MahasiswaController mahasiswaController = new MahasiswaController();
    DosenController dosenController = new DosenController();
    StaffController staffController = new StaffController();

    public void render() {
        boolean running = true;
        while (running) {
            System.out.println("Menu Mahasiswa");
            System.out.println("1. print user data based on name");
            System.out.println("2. print NA mahasiswa");
            System.out.println("3. print rata-rata NA mahasiswa");
            System.out.println("4. print mahasiswa tidak lulus");
            System.out.println("5. print daftar mata kuliah yang diambil mahasiswa");
            System.out.println("6. print total jam kerja dosen");
            System.out.println("7. print gaji karyawan");
            System.out.println("0. exit");
            System.out.print("pilihan menu: ");
            int menu = CLIUtil.getInt();
            CLIUtil.getString();

            switch (menu) {
                case 0:
                    running = false;
                    break;
                case 1:
                    handlePrintUserData();
                    break;
                case 2:
                    handlePrintNilaiAkhir();
                    break;
                case 3:
                    handlePrintRataNA();
                    break;
                case 4:
                    handlePrintMhsTdkLulus();
                    break;
                case 5:
                    handleDaftarMatkulAmbil();
                    break;
                case 6:
                    handleTotalJamKerja();
                    break;
                case 7:
                    handleGajiKaryawan();
                    break;
                default:
                    break;
            }
        }
    }

    private void handlePrintUserData() {
        System.out.print("masukkan nama: ");
        String nama = CLIUtil.getString();
        for (User user : userController.printMenuByUserData(nama)) {
            System.out.println(user.toString());
        }
    }

    private void handlePrintNilaiAkhir() {
        System.out.print("masukkan nim: ");
        String nim = CLIUtil.getString();
        System.out.print("apakah mahasiswa doktor? (0/1): ");
        int isDoktor = CLIUtil.getInt();
        CLIUtil.getString();
        if (isDoktor == 0) {
            System.out.print("masukkan kode mata kuliah: ");
            String kodeMK = CLIUtil.getString();
            System.out.println(mahasiswaController.calculateNA(nim, kodeMK));
        } else {
            System.out.println(mahasiswaController.calculateNA(nim));
        }
    }

    private void handlePrintRataNA() {
        System.out.print("masukkan kode mata kuliah: ");
        String kodeMK = CLIUtil.getString();
        System.out.println(mahasiswaController.calculateRataRataNA(kodeMK));
    }

    private void handlePrintMhsTdkLulus() {
        System.out.println("masukkan kode mata kuliah: ");
        String kodeMK = CLIUtil.getString();
        System.out.println(mahasiswaController.calculateMhsTdkLulus(kodeMK));
    }

    private void handleDaftarMatkulAmbil() {
        System.out.print("masukkan nim: ");
        String nim = CLIUtil.getString();
        System.out.println(mahasiswaController.getMKAmbil(nim));
    }

    private void handleTotalJamKerja() {
        System.out.print("masukkan NIK: ");
        String nik = CLIUtil.getString();
        System.out.println(dosenController.calculateTotalJam(nik));
    }

    private void handleGajiKaryawan() {
        System.out.print("masukkan NIK: ");
        String nik = CLIUtil.getString();
        System.out.println(staffController.calculateGaji(nik));
    }
}
