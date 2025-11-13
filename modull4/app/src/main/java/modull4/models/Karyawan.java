package modull4.models;

import java.util.ArrayList;
import modull4.ForEnum.EnumUserType;

public class Karyawan extends Staff implements Payable {
    private Double salary;
    private ArrayList<PresensiStaff> presensiStaff;

    public Karyawan(String nik, String nama, String alamat, String tempatLahir, String tanggalLahir, String telepon,
            double salary) {
        super(EnumUserType.KARYAWAN, nik, nama, tempatLahir, tanggalLahir, alamat, telepon);
        this.salary = salary;
        this.presensiStaff = new ArrayList<>();
    }

    @Override
    public double calculatePayment() {
        return this.getSalary();
    }

    public double getSalary() {
        return salary;
    }

    public ArrayList<PresensiStaff> getPresensiStaff() {
        return presensiStaff;
    }

    @Override
    public String toString() {
        String daftarPresensi = "";

        for (PresensiStaff presensi : this.presensiStaff) {
            daftarPresensi += "\n  - " + presensi.toString();
        }
        return "--- " + EnumUserType.KARYAWAN + " ---\n " + super.toString() + "\nSalary: " + salary + "\nDaftar Presensi: " + daftarPresensi;
    }
}