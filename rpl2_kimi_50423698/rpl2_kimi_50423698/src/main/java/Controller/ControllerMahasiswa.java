package Controller;

import java.util.List;
import javax.swing.JOptionPane;
import Model.DataMahasiswa;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import service.MahasiswaService;
import View.ViewMahasiswa;

public class ControllerMahasiswa {

    private ViewMahasiswa view;
    private MahasiswaService service;
    private List<DataMahasiswa> daftarMahasiswa;
    private int selectedId = -1;

    public ControllerMahasiswa(ViewMahasiswa view) {
        this.view = view;

        // Inisialisasi Spring IoC Container dari applicationContext.xml
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Mengambil objek MahasiswaService yang sudah dirakit oleh Spring Container
        this.service = (MahasiswaService) context.getBean("mahasiswaService");

        initController();
        muatData();
    }

    private void initController() {
        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = view.tblMahasiswa.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarMahasiswa.size()) {
                    DataMahasiswa mhs = daftarMahasiswa.get(selectedRow);
                    selectedId = mhs.getIdMahasiswa();

                    view.txtNPM.setText(mhs.getNpmMahasiswa());
                    view.txtNama.setText(mhs.getNamaMahasiswa());
                    view.txtKelas.setText(mhs.getKelasMahasiswa());
                }
            }
        });
    }

    private void muatData() {
        daftarMahasiswa = service.getAll();
        tampilkanData();
    }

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
        JOptionPane.showMessageDialog(view, "Data berhasil disimpan via Spring Service!");
    }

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
        mahasiswa.setIdMahasiswa(selectedId);

        service.update(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil diperbarui via Spring Service!");
    }

    private void hapusMahasiswa() {
        int selectedRow = view.tblMahasiswa.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang ingin dihapus!");
            return;
        }

        DataMahasiswa mhsDipilih = daftarMahasiswa.get(selectedRow);
        service.hapus(mhsDipilih.getIdMahasiswa());

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil dihapus via Spring Service!");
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
