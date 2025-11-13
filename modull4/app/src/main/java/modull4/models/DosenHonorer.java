package modull4.models;

import modull4.ForEnum.EnumUserType;

public class DosenHonorer extends Dosen implements Payable{
    private double honorPerSks;

    public DosenHonorer(String nik, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp, String departemen,double honorPerSks) {
        super(EnumUserType.DOSEN_HONORER, nik, nama, alamat, tempatLahir, tanggalLahir, noTelp, departemen);
        this.honorPerSks = honorPerSks;
    }

    @Override
    public double calculatePayment() {
        int totalSKS = 0;

        for(MatkulAjar mkAjar : getMatkulAjar()) {
            totalSKS += mkAjar.getMataKuliah().getSks();
        }
        
        return totalSKS * honorPerSks;
    }

    public double getHonorPerSks() {
        return honorPerSks;
    }

    @Override
    public String toString() {
        return "--- " + EnumUserType.DOSEN_HONORER + " --- \n" + super.toString() + "\nHonor Per SKS: " + honorPerSks;
    }
}
