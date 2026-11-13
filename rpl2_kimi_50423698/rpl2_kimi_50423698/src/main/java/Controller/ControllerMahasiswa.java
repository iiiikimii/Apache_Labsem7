/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.List;
import javax.swing.JOptionPane;
import Model.DataMahasiswa;
import service.MahasiswaService;
import View.ViewMahasiswa;

public class ControllerMahasiswa {

    private ViewMahasiswa view;
    private MahasiswaService service;
    private List<DataMahasiswa> daftarMahasiswa;

    // Variabel penampung ID primary key database untuk proses Update
    private int selectedId = -1;

    public ControllerMahasiswa(ViewMahasiswa view) {
        this.view = view;
        this.service = new MahasiswaService();
        initController();
        muatData(); // Mengambil data awal dari database MySQL
    }

    private void initController() {
        // Daftarkan aksi 3 tombol (Simpan, Ubah, Hapus)
        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        // Event saat baris di tabel diklik: ambil data dan simpan ID databasenya
        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = view.tblMahasiswa.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarMahasiswa.size()) {
                    DataMahasiswa mhs = daftarMahasiswa.get(selectedRow);
                    selectedId = mhs.getIdMahasiswa(); // Simpan ID database

                    view.txtNPM.setText(mhs.getNpmMahasiswa());
                    view.txtNama.setText(mhs.getNamaMahasiswa());
                    view.txtKelas.setText(mhs.getKelasMahasiswa());
                }
            }
        });
    }

    // READ: Ambil dari MySQL via Hibernate
    private void muatData() {
        daftarMahasiswa = service.getAll();
        tampilkanData();
    }

    // CREATE: Simpan record baru ke MySQL
    private void simpanMahasiswa() {
        String npm = view.txtNPM.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        DataMahasiswa mahasiswa = new DataMahasiswa(npm, nama, kelas);
        service.simpan(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil disimpan ke Database!");
    }

    // UPDATE: Perbarui data di MySQL berdasarkan selectedId
    private void ubahMahasiswa() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String npm = view.txtNPM.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        DataMahasiswa mahasiswa = new DataMahasiswa(npm, nama, kelas);
        mahasiswa.setIdMahasiswa(selectedId); // Pasang ID lama agar Hibernate mengenali barisnya

        service.update(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil diperbarui di Database!");
    }

    // DELETE: Hapus dari MySQL berdasarkan ID
    private void hapusMahasiswa() {
        int selectedRow = view.tblMahasiswa.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel yang ingin dihapus!");
            return;
        }

        DataMahasiswa mhsDipilih = daftarMahasiswa.get(selectedRow);
        service.hapus(mhsDipilih.getIdMahasiswa());

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil dihapus dari Database!");
    }

    private void tampilkanData() {
        view.tableModel.setRowCount(0);
        for (DataMahasiswa mhs : daftarMahasiswa) {
            view.tableModel.addRow(new Object[]{
                mhs.getNpmMahasiswa(),
                mhs.getNamaMahasiswa(),
                mhs.getKelasMahasiswa()
            });
        }
    }

    private void bersihkanForm() {
        selectedId = -1;
        view.txtNPM.setText("");
        view.txtNama.setText("");
        view.txtKelas.setText("");
        view.tblMahasiswa.clearSelection();
    }
}
