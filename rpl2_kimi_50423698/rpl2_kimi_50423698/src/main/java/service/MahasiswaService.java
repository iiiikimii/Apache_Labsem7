package service;

import dao.MahasiswaDAO;
import Model.DataMahasiswa;
import java.util.List;

public class MahasiswaService {

    private MahasiswaDAO mahasiswaDAO;

    public MahasiswaService() {
        this.mahasiswaDAO = new MahasiswaDAO();
    }

    public void simpan(DataMahasiswa mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<DataMahasiswa> getAll() {
        return mahasiswaDAO.getAll();
    }

    // --- TAMBAHAN DI DOKUMENTASI P4 ---
    public void update(DataMahasiswa mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}