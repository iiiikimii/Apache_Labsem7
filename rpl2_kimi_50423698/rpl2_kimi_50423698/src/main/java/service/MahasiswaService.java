package service;

import dao.MahasiswaDAO;
import Model.DataMahasiswa;
import java.util.List;

public class MahasiswaService {

    private MahasiswaDAO mahasiswaDAO;

    // Constructor kosong wajib ada untuk Spring
    public MahasiswaService() {
    }

    // Setter untuk Dependency Injection via Spring
    public void setMahasiswaDAO(MahasiswaDAO mahasiswaDAO) {
        this.mahasiswaDAO = mahasiswaDAO;
    }

    public void simpan(DataMahasiswa mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<DataMahasiswa> getAll() {
        return mahasiswaDAO.getAll();
    }

    public void update(DataMahasiswa mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}
