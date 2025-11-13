package modull4.models;

import modull4.ForEnum.EnumUserType;

public class DosenTetap extends Dosen implements Payable{
    private double salary;

    public DosenTetap(String nik, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp, String departemen,double salary) {
        super(EnumUserType.DOSEN_TETAP, nik, nama, tempatLahir, tanggalLahir, alamat, noTelp, departemen);
        this.salary = salary;
    }

    @Override
    public double calculatePayment() {
        return this.getSalary();
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "--- " + EnumUserType.DOSEN_TETAP + " ---\n" + super.toString() + "\nsalary: " + salary;
    }
}
