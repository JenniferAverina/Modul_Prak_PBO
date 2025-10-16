package pertemuan2.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pertemuan2.database.database;
import pertemuan2.models.Jurusan;

public class JurusanRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    public static Jurusan getJurusanByKode(String kode) {
        String sql = "SELECT kodeJurusan, namaJurusan FROM Jurusan WHERE kodeJurusan = ?";
        Jurusan jurusan = null;
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            preStatement.setString(1, kode);
            ResultSet rs = preStatement.executeQuery();
            if (rs.next()) {
                jurusan = new Jurusan(rs.getString("namaJurusan"), rs.getString("kodeJurusan")); //nama di tabelnya
            } else {
                System.out.println("Jurusan dengan kode: " + kode + " tidak ditemukan");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return jurusan;
    }

    public static List<Jurusan> findAllJurusan() {
        List<Jurusan> list = new ArrayList<>();
        String sql = "SELECT * FROM Jurusan";
        try {
            PreparedStatement preStatement = conn.prepareStatement(sql);
            ResultSet rs = preStatement.executeQuery();

            while (rs.next()) {
                list.add(new Jurusan(rs.getString("kodeJurusan"), rs.getString("namaJurusan")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insert(Jurusan jurusan) {
        String sql = "INSERT INTO jurusan (kodeJurusan, namaJurusan) VALUES (?, ?)";
        try (PreparedStatement preStatement = conn.prepareStatement(sql)) {
            preStatement.setString(1, jurusan.kode);
            preStatement.setString(2, jurusan.nama);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void update(Jurusan jurusan) {
        String sql = "UPDATE jurusan SET namaJurusan = ? WHERE kodeJurusan = ?";
        try (PreparedStatement preStatement = conn.prepareStatement(sql)) {
            preStatement.setString(1, jurusan.nama);
            preStatement.setString(2, jurusan.kode);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void delete(String kode) {
        String sql = "DELETE FROM Jurusan WHERE kodeJurusan = ?";
        try (PreparedStatement preStatement = conn.prepareStatement(sql)) {
            preStatement.setString(1, kode);
            preStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
