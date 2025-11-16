package modull4.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modull4.util.Database;

public class KaryawanRepository {
    private static final Connection conn = Database.connect();

    public double getGaji(String nik) {
        double gaji = 0;
        try {
            String sql = "SELECT u.user_type FROM user u WHERE user_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nik);
            ResultSet rs = ps.executeQuery();
            rs.next();
            String userType = rs.getString("user_type");
            PreparedStatement psPresensi = conn
                    .prepareStatement("SELECT COUNT(*) AS total FROM presensi_staff WHERE nik = ? AND status = 1");
            psPresensi.setString(1, nik);
            ResultSet rsPresensi = psPresensi.executeQuery();
            rsPresensi.next();
            int presensi_total = rsPresensi.getInt("total");
            switch (userType) {
                case "KARYAWAN":
                    PreparedStatement psKaryawan = conn.prepareStatement("SELECT salary FROM karyawan WHERE nik = ?");
                    psKaryawan.setString(1, nik);
                    ResultSet rsKaryawan = psKaryawan.executeQuery();
                    rsKaryawan.next();
                    Double salary = rsKaryawan.getDouble("salary");
                    gaji = ((double) presensi_total / 22) * salary;
                    break;
                case "DOSEN_TETAP":
                    PreparedStatement psDTetap = conn.prepareStatement("SELECT salary FROM dosen_tetap WHERE nik = ?");
                    psDTetap.setString(1, nik);
                    ResultSet rsDTetap = psDTetap.executeQuery();
                    rsDTetap.next();
                    Double salary1 = rsDTetap.getDouble("salary");
                    gaji = salary1 + (presensi_total * 25000);
                    break;
                case "DOSEN_HONORER":
                    PreparedStatement psDHonorer = conn
                            .prepareStatement("SELECT honor_per_sks FROM dosen_honorer WHERE nik = ?");
                    psDHonorer.setString(1, nik);
                    ResultSet rsDHonorer = psDHonorer.executeQuery();
                    rsDHonorer.next();
                    Double honorPerSks = rsDHonorer.getDouble("honor_per_sks");
                    gaji = presensi_total * honorPerSks;
                    break;
                default:
                    break;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gaji;
    }
    

}
