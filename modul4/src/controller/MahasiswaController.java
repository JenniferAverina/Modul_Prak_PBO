package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import models.Mahasiswa;
import repository.MahasiswaRepository;
import util.Database;

import models.Mahasiswa;
public class MahasiswaController {
    private MahasiswaRepository mahasiswaRepository;

    public MahasiswaController() {
        mahasiswaRepository = new MahasiswaRepository();
    }

    public List<Mahasiswa> findAllMahasiswa() {
        return mahasiswaRepository.findAll();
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