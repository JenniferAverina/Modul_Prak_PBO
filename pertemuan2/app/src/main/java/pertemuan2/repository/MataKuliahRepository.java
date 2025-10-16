package pertemuan2.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.database;
import pertemuan2.models.Jurusan;
import pertemuan2.models.Mahasiswa;
import pertemuan2.models.MataKuliah;

public class MataKuliahRepository {
    private static final Connection conn; 
    
    static {
        conn = Database.connect();
    }

    public static void addMatkul(String kode, String nama, int sks) {
        try {
            String sql = "INSERT INTO Matkul(namaMK, kodeMK, sks) VALUES (?, ?, ?)";
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, nama);
            preStatement.setString(2, kode);
            preStatement.setInt(3, sks);
            preStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteMatkul(String kode) {
        try {
            String sql = "DELETE FROM Matkul WHERE kode = ?";
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, kode);
            preStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateMatkul(String kodeJurusan, String kodeMK) {
        try {
            String sql = "UPDATE Matkul SET kodeJurusan = ? WHERE kodeMK = ?";
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, kodeJurusan);
            preStatement.setString(2,kodeMK);
            preStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<MataKuliah> getAllMatkul() {
        List<MataKuliah> result = new ArrayList<>();
        String sql = "SELECT kodeMK, namaMK, sks FROM Matkul";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            ResultSet rs = preStatement.executeQuery();
            
            while (rs.next()) {
                result.add(new MataKuliah(rs.getString("kodeMK"), rs.getString("namaMK"), rs.getInt("sks")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    // public static void inputMKJurusan(String kodeJurusan, String kodeMK) {
    //     try {
    //         String sql = "INSERT INTO junction_jurusan_mk (kodeJurusan, kodeMK) VALUES (?, ?)";
    //         PreparedStatement preStatement = conn.prepareStatement(sql);
    //         preStatement.setString(1, kodeJurusan);
    //         preStatement.setString(2, kodeMK);
    //         preStatement.executeUpdate();
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }
}
