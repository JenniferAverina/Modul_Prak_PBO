package modull4.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modull4.models.DosenHonorer;
import modull4.models.DosenTetap;
import modull4.models.Karyawan;
import modull4.models.Mahasiswa;
import modull4.models.User;
import modull4.util.Database;

public class UserRepository {
    private ArrayList<User> users = new ArrayList<>();

    private static final Connection conn = Database.connect();

    public ArrayList<User> findUserByname(String nama) {
        String sql = "SELECT * FROM user WHERE nama = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String name = rs.getString("nama");
                String nim = rs.getString("user_id");
                String tempatLahir = rs.getString("tempat_lahir");
                String tanggalLahir = rs.getString("tanggal_Lahir");
                String alamat = rs.getString("alamat");
                String noTelp = rs.getString("telepon");
                String usertype = rs.getString("user_type");

                String sql2;
                PreparedStatement ps2;
                ResultSet rs2;
                switch (usertype) {
                    case "MAHASISWA":
                        sql2 = "SELECT * FROM mahasiswa WHERE nim = ?";
                        ps2 = conn.prepareStatement(sql2);
                        ps2.setString(1, nim);
                        rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            String kodeJurusan = rs2.getString("kode_jurusan");
                            users.add(new Mahasiswa(nim, kodeJurusan, name, tempatLahir, tanggalLahir, alamat, noTelp));
                        } else {
                            System.out.println("mahasiswa tidak terdaftar di jurusan");
                        }
                        break;
                    case "DOSEN_TETAP":
                        sql2 = "SELECT * FROM dosen d JOIN dosen_tetap dt ON d.nik = dt.nik WHERE dt.nik = ?";
                        ps2 = conn.prepareStatement(sql2);
                        ps2.setString(1, nim);
                        rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            String department = rs2.getString("departemen");
                            double salary = rs2.getDouble("salary");
                            users.add(new DosenTetap(nim, name, tempatLahir, tanggalLahir, alamat, noTelp, department,
                                    salary));
                        } else {
                            System.out.println("dosen tetap tidak terdaftar di jurusan");

                        }
                        break;
                    case "DOSEN_HONORER":
                        sql2 = "SELECT * FROM dosen d JOIN dosen_honorer dh ON d.nik = dh.nik WHERE dh.nik = ?";
                        ps2 = conn.prepareStatement(sql2);
                        ps2.setString(1, nim);
                        rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            String department = rs2.getString("departemen");
                            double honorPerSks = rs2.getDouble("honor_per_sks");
                            users.add(new DosenHonorer(nim, name, tempatLahir, tanggalLahir, alamat, noTelp, department,
                                    honorPerSks));
                        } else {
                            System.out.println("dosen honorer tidak terdaftar di jurusan");

                        }
                        break;
                    case "KARYAWAN":
                        sql2 = "SELECT * FROM karyawan WHERE nik = ?";
                        ps2 = conn.prepareStatement(sql2);
                        ps2.setString(1, nim);
                        rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            double salary = rs2.getDouble("salary");
                            users.add(new Karyawan(nim, name, alamat, tempatLahir, tanggalLahir, noTelp, salary)); 
                        } else {
                            System.out.println("karyawan tidak terdaftar di jurusan");
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

}
