package pertemuan2.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.Database;
import pertemuan2.models.Jurusan;
import pertemuan2.models.Mahasiswa;

public class MahasiswaRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    // CREATE
    public static void addMahasiswa(Mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nim, nama, kodeJurusan) VALUES (?, ?, ?)";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, mhs.nim);
            preStatement.setString(2, mhs.nama);
            preStatement.setString(3, mhs.jurusan.kode);
            preStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public static List<Mahasiswa> getAllMahasiswa() {
        List<Mahasiswa> result = new ArrayList<>();
        String sql = "SELECT nim, nama, kodeJurusan FROM Mahasiswa JOIN Jurusan ON Mahasiswa.kodeJurusan = Jurusan.kodeJurusan";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            ResultSet rs = preStatement.executeQuery();

            while (rs.next()) {
                result.add(new Mahasiswa(rs.getString("nim"), rs.getString("nama"),
                        new Jurusan(rs.getString("namaJurusan"), rs.getString("kodeJurusan"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    // READ BY NIM
    public static Mahasiswa getMahasiswaByNim(String nim) {
        String sql = "SELECT nim, namaJurusan, kodeJurusan FROM Mahasiswa WHERE nim = ?";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, nim);
            ResultSet rs = preStatement.executeQuery();
            if (rs.next()) {
                return new Mahasiswa(rs.getString("nim"), rs.getString("nama"),
                        new Jurusan(rs.getString("namaJurusan"), rs.getString("kodeJurusan")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public static void updateMahasiswa(Mahasiswa mhs) {
        String sql = "UPDATE mahasiswa SET nama = ?, nim = ?, kodeJurusan = ? WHERE nim = ?";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, mhs.nama);
            preStatement.setString(2, mhs.nim);
            preStatement.setString(3, mhs.jurusan.kode);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteMahasiswa(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nim);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
