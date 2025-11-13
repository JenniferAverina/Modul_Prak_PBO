package modul4.view.mahasiswa;

import modul4.controller.MahasiswaController;
import modul4.util.CLIUtil;;

public class MahasiswaView {
    MahasiswaController mahasiswaController;

    public MahasiswaView() {
        this.mahasiswaController = new MahasiswaController();
    }

    // public void render() {
    //     int menu = this.getMenuInput();
    //     while (menu != 0) {
    //         this.handleMenu(menu);
    //         menu = this.getMenuInput();
    //     }

    // }

    private void getMenuInput() {
        int menuUtama = -1;
        while (menuUtama != 0) {
            System.out.println("Menu Mahasiswa");
            System.out.println("1. Show all mhs");
            System.out.println("2. Add mhs");
            System.out.println("3. edit mhs");
            System.out.println("4. delete mhs");
            System.out.println("0. exit");
            System.out.println("Pilih menu: ");
            menuUtama = CLIUtil.getInt();
            switch (menuUtama) {
                case 1:
                    
                    break;
            
                default:
                    break;
            }
        }
    }

    public void renderListMahasiswa() {
        var mahasiswas = this.mahasiswaController.findAll();
    }

    private void handleMenu(int menu) {
        switch (menu) {
            case 1:
                List<Mahasiswa> mahasiswas = this.mahasiswaController.findAll();

                break;
            case 2:
                this.addMahasiswa();
                break;
            case 3:
                this.editMahasiswa();
                break;
            case 4:
                this.deleteMahasiswa();
                break;
            default:
                System.out.println("Menu tidak valid");
        }
    }
}
