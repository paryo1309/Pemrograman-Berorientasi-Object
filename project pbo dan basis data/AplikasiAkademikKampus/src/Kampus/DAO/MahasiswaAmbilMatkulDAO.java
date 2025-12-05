package Kampus.DAO;

import Kampus.model.MahasiswaAmbilMatkul; 
import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;
import Kampus.KoneksiBD; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaAmbilMatkulDAO {
    private MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
    private MataKuliahDAO mataKuliahDAO = new MataKuliahDAO();
    private SemesterDAO semesterDAO = new SemesterDAO();

    public MahasiswaAmbilMatkul addMahasiswaAmbilMatkul(MahasiswaAmbilMatkul mam) {
        String sql = "INSERT INTO mahasiswa_ambil_matkul (id_mahasiswa, id_mk, id_semester) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, mam.getIdMahasiswa());
            pstmt.setInt(2, mam.getIdMk());
            pstmt.setInt(3, mam.getIdSemester());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    mam.setId(rs.getInt(1));
                    System.out.println("Mahasiswa Ambil Matkul berhasil ditambahkan dengan ID: " + mam.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan Mahasiswa Ambil Matkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return mam;
    }

    //Mengambil data MahasiswaAmbilMatkul berdasarkan ID.
    //Mengembalikan objek MahasiswaAmbilMatkul, atau null jika tidak ditemukan.
    public MahasiswaAmbilMatkul getMahasiswaAmbilMatkulById(int id) {
        String sql = "SELECT * FROM mahasiswa_ambil_matkul WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        MahasiswaAmbilMatkul mam = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mam = new MahasiswaAmbilMatkul();
                mam.setId(rs.getInt("ID"));
                mam.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                mam.setIdMk(rs.getInt("id_mk"));
                mam.setIdSemester(rs.getInt("id_semester"));

                mam.setMahasiswa(mahasiswaDAO.getMahasiswaById(mam.getIdMahasiswa()));
                mam.setMataKuliah(mataKuliahDAO.getMataKuliahById(mam.getIdMk()));
                mam.setSemester(semesterDAO.getSemesterById(mam.getIdSemester()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan Mahasiswa Ambil Matkul berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return mam;
    }

    public List<MahasiswaAmbilMatkul> getMahasiswaAmbilMatkulByMahasiswaId(int idMahasiswa) {
        List<MahasiswaAmbilMatkul> mamList = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa_ambil_matkul WHERE id_mahasiswa = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idMahasiswa);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                MahasiswaAmbilMatkul mam = new MahasiswaAmbilMatkul();
                mam.setId(rs.getInt("ID"));
                mam.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                mam.setIdMk(rs.getInt("id_mk"));
                mam.setIdSemester(rs.getInt("id_semester"));

                mam.setMataKuliah(mataKuliahDAO.getMataKuliahById(mam.getIdMk()));
                mam.setSemester(semesterDAO.getSemesterById(mam.getIdSemester()));
                mamList.add(mam);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan Mahasiswa Ambil Matkul untuk Mahasiswa ID " + idMahasiswa + ": " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return mamList;
    }

    //Mengambil semua data MahasiswaAmbilMatkul dari database.
    //Mengembalikan daftar objek MahasiswaAmbilMatkul.
    public List<MahasiswaAmbilMatkul> getAllMahasiswaAmbilMatkul() {
        List<MahasiswaAmbilMatkul> mamList = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa_ambil_matkul";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setQueryTimeout(10); // Menambahkan timeout 10 detik
            rs = pstmt.executeQuery();

            while (rs.next()) {
                MahasiswaAmbilMatkul mam = new MahasiswaAmbilMatkul();
                mam.setId(rs.getInt("ID"));
                mam.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                mam.setIdMk(rs.getInt("id_mk"));
                mam.setIdSemester(rs.getInt("id_semester"));

                mam.setMahasiswa(mahasiswaDAO.getMahasiswaById(mam.getIdMahasiswa()));
                mam.setMataKuliah(mataKuliahDAO.getMataKuliahById(mam.getIdMk()));
                mam.setSemester(semesterDAO.getSemesterById(mam.getIdSemester()));

                mamList.add(mam);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua Mahasiswa Ambil Matkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return mamList;
    }

        //Menghapus data MahasisaAmbilMatkul dari database berdasarkan ID.
    public void deleteMahasiswaAmbilMatkul(int id) {
        String sql = "DELETE FROM mahasiswa_ambil_matkul WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Mahasiswa Ambil Matkul dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada Mahasiswa Ambil Matkul dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus Mahasiswa Ambil Matkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); // Menggunakan KoneksiBD
        }
    }
}