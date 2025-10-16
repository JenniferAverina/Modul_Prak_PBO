package modul4.view.mahasiswa;
import modul4.util.CLIUtil;;

public class MahasiswaView {
    MahasiswaAddView mahasiswaAddView;

    public MahasiswaView() {
        this.mahasiswaAddView = new MahasiswaAddView();
    }
    public void render() {
        System.out.println("Menu Mahasiswa");
        System.out.println("1. Show all mhs");
        System.out.println("2. Add mhs");
        System.out.println("3. edit mhs");
        System.out.println("4. delete mhs");
        System.out.println("0. exit");
        handleMenuInput();
    }

    private void handleMenuInput() {
        int menuInput = CLIUtil.getInt();

        switch (menuInput) {
            case 2:
                mahasiswaAddView.render();
                break;
        }
    }
}
