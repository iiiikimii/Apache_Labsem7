package dao;

import config.HibernateUtil;
import Model.DataMahasiswa;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MahasiswaDAO {

    public void simpan(DataMahasiswa mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(mahasiswa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<DataMahasiswa> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM DataMahasiswa", DataMahasiswa.class).list();
        }
    }

    // --- TAMBAHAN DI DOKUMENTASI P4 ---
    public void update(DataMahasiswa mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(mahasiswa); // Mengubah baris data di DB berdasarkan ID
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void hapus(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            DataMahasiswa mahasiswa = session.get(DataMahasiswa.class, id);
            if (mahasiswa != null) {
                session.remove(mahasiswa);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
