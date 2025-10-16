package modul4.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import modul4.models.Mahasiswa;
import modul4.repository.MahasiswaRepository;
import modul4.util.Database;

public class MahasiswaController {
    private MahasiswaRepository mahasiswaRepository;

    public MahasiswaController() {
        mahasiswaRepository = new MahasiswaRepository();
    }

    public void add(String nim, String kodeJurusan, String nama, String tempatLahir, String tanggalLahir, String alamat, String noTelp) {
        mahasiswaRepository.add(nim, kodeJurusan, nama, tempatLahir, tanggalLahir, alamat, noTelp);
        
    }

    public void delete() {

    }

    public void update() {

    }

    // pake array karena mau nampilin semua mahasiswa
    public Mahasiswa[] findAll() {
        // contoh jelek (krn dia duplikat): 
        // connection prepare statement get all mahasiswa
        // connection prepared statement get all jurusan (padahal ada du
        // JurusanController.findAll)
        // resolve object 1 per 1
        // yg bagus pake MahasiswaRepository
        return new Mahasiswa[0];
    }

    public Mahasiswa get(String nim) { // spesifik ngambil 1 record. jd kt input nim yg keluar nim itu sendiri
        return null;
    }
}
