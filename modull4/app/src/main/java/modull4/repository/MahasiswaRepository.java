package modull4.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modull4.models.Mahasiswa;

import modull4.util.Database;

public class MahasiswaRepository {

    private static final Connection conn = Database.connect();

    public String getCalculateNARepo(String nim, String kodeMK) {
        String sql = "SELECT * FROM matkul_ambil WHERE nim = ? AND kode_mk = ?";

        double total = 0;
        double n1 = 0, n2 = 0, n3 = 0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nim);
            ps.setString(2, kodeMK);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nim1 = rs.getString("nim");
                String kodeMK1 = rs.getString("kode_mk");
                n1 = rs.getDouble("nilai_1");
                n2 = rs.getDouble("nilai_2");
                n3 = rs.getDouble("nilai_3");
                total = (n1 + n2 + n3) / 3;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "total NA mahasiswa S1/S2: " + total;
    }

    public String getCalculateNARepo(String nim) {
        String sql = "SELECT * FROM mahasiswa_dokter WHERE nim = ?";
        double total = 0;
        double sidang1 = 0, sidang2 = 0, sidang3 = 0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nim);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nim1 = rs.getString("nim");
                sidang1 = rs.getDouble("sidang_1");
                sidang2 = rs.getDouble("sidang_2");
                sidang3 = rs.getDouble("sidang_3");
                total = (sidang1 + sidang2 + sidang3) / 3;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "total NA mahasiswa S3: " + total;
    }

    public String getCalculateAvgNARepo(String kodeMK) {
        String sql = "SELECT * FROM matkul_ambil WHERE kode_mk = ?";

        double totalAvgNA = 0;
        double n1 = 0, n2 = 0, n3 = 0;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kodeMK);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String kodeMK1 = rs.getString("kode_mk");
                n1 = rs.getDouble("nilai_1");
                n2 = rs.getDouble("nilai_2");
                n3 = rs.getDouble("nilai_3");
                totalAvgNA = (n1 + n2 + n3) / 3;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "total average NA mahasiswa: " + totalAvgNA;
    }

    public String getCalculateMhsTdkLulus(String KodeMK) {
        String sql = "SELECT nilai_1, nilai_2, nilai_3 FROM matkul_ambil WHERE kode_mk = ?";
        int banyakMhsTdkLulus = 0;
        int totalMhs = 0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, KodeMK);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int n1 = rs.getInt("nilai_1");
                int n2 = rs.getInt("nilai_2");
                int n3 = rs.getInt("nilai_3");
                int na = (n1 + n2 + n3) / 3;
                if (na < 56) {
                    banyakMhsTdkLulus++;
                }
                totalMhs++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return banyakMhsTdkLulus + " dari " + totalMhs + " mahasiswa tidak lulus mata kuliah " + KodeMK;
    }

    public String getMatkulAmbil(String nim) {
        String sql = "SELECT mk.*, (SELECT COUNT(*) FROM presensi p WHERE p.matkul_ambil_id = ma.matkul_ambil_id) AS total FROM matkul_ambil ma JOIN matakuliah mk ON mk.kode_mk = ma.kode_mk WHERE nim = ?";
        String hasil = "";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nim);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil += rs.getString("nama_mk") + "(" + rs.getString("sks") + "): kehadiran: " + rs.getString("total") + "\n";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }
}
