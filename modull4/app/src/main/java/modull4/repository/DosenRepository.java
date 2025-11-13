package modull4.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modull4.util.Database;

public class DosenRepository {
    private static final Connection conn = Database.connect();

    public String getTotalJam(String nik) {
        String sql = "SELECT SUM(ps.jam) AS total FROM presensi_staff ps WHERE ps.nik = ? AND ps.status = 1";
        int totalJam = 0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nik);
            ResultSet rs = ps.executeQuery();
            rs.next();
            totalJam = rs.getInt("total");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "total jam ajar: " + totalJam;
    }
}
