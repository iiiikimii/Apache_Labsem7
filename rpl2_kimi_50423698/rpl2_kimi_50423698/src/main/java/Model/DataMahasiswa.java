package Model;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_mahasiswa")
public class DataMahasiswa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMahasiswa;

    @Column(name = "npmMahasiswa", nullable = false, length = 20)
    private String npmMahasiswa;

    @Column(name = "namaMahasiswa", nullable = false, length = 100)
    private String namaMahasiswa;

    @Column(name = "kelasMahasiswa", nullable = false, length = 20)
    private String kelasMahasiswa;

    public DataMahasiswa() {
    }

    public DataMahasiswa(String npm, String nama, String kelas) {
        this.npmMahasiswa = npm;
        this.namaMahasiswa = nama;
        this.kelasMahasiswa = kelas;
    }

    public int getIdMahasiswa() {
        return idMahasiswa;
    }

    public void setIdMahasiswa(int id) {
        this.idMahasiswa = id;
    }

    public String getNpmMahasiswa() {
        return npmMahasiswa;
    }

    public void setNpmMahasiswa(String npm) {
        this.npmMahasiswa = npm;
    }

    public String getNamaMahasiswa() {
        return namaMahasiswa;
    }

    public void setNamaMahasiswa(String nama) {
        this.namaMahasiswa = nama;
    }

    public String getKelasMahasiswa() {
        return kelasMahasiswa;
    }

    public void setKelasMahasiswa(String kelas) {
        this.kelasMahasiswa = kelas;
    }
}
