package Kampus.DAO;

import Kampus.model.kelas; 
import Kampus.model.Mahasiswa;
import Kampus.model.Prodi;
import Kampus.model.Semester;
import Kampus.KoneksiBD; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {
    private KelasDAO kelasDAO = new KelasDAO();
    private ProdiDAO prodiDAO = new ProdiDAO();
    private SemesterDAO semesterDAO = new SemesterDAO();

    public Mahasiswa addMahasiswa(Mahasiswa mahasiswa) {
        String sql = "INSERT INTO mahasiswa (id_kelas, id_prodi, id_semester, nim, no_HP, email, nama) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, mahasiswa.getIdKelas());
            pstmt.setInt(2, mahasiswa.getIdProdi());
            pstmt.setInt(3, mahasiswa.getIdSemester());
            pstmt.setString(4, mahasiswa.getNim());
            pstmt.setString(5, mahasiswa.getNoHp());
            pstmt.setString(6, mahasiswa.getEmail());
            pstmt.setString(7, mahasiswa.getNama());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    mahasiswa.setId(rs.getInt(1));
                    System.out.println("Mahasiswa berhasil ditambahkan dengan ID: " + mahasiswa.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan mahasiswa: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return mahasiswa;
    }
    //Mengambil data Mahasiswa berdasarkan ID.
    //Mengembalikan objek Mahasiswa, atau null jika tidak ditemukan.
    public Mahasiswa getMahasiswaById(int id) {
        String sql = "SELECT * FROM mahasiswa WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Mahasiswa mahasiswa = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mahasiswa = new Mahasiswa();
                mahasiswa.setId(rs.getInt("ID"));
                mahasiswa.setIdKelas(rs.getInt("id_kelas"));
                mahasiswa.setIdProdi(rs.getInt("id_prodi"));
                mahasiswa.setIdSemester(rs.getInt("id_semester"));
                mahasiswa.setNim(rs.getString("nim"));
                mahasiswa.setNoHp(rs.getString("no_HP"));
                mahasiswa.setEmail(rs.getString("email"));
                mahasiswa.setNama(rs.getString("nama"));

                mahasiswa.setKelas(kelasDAO.getKelasById(mahasiswa.getIdKelas()));
                mahasiswa.setProdi(prodiDAO.getProdiById(mahasiswa.getIdProdi()));
                mahasiswa.setSemester(semesterDAO.getSemesterById(mahasiswa.getIdSemester()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan mahasiswa berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return mahasiswa;
    }

    //Mengambil semua data Mahasiswa dari database.
    //Mengembalikan daftar objek Mahasiswa.
    public List<Mahasiswa> getAllMahasiswa() {
        List<Mahasiswa> mahasiswaList = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Mahasiswa mahasiswa = new Mahasiswa();
                mahasiswa.setId(rs.getInt("ID"));
                mahasiswa.setIdKelas(rs.getInt("id_kelas"));
                mahasiswa.setIdProdi(rs.getInt("id_prodi"));
                mahasiswa.setIdSemester(rs.getInt("id_semester"));
                mahasiswa.setNim(rs.getString("nim"));
                mahasiswa.setNoHp(rs.getString("no_HP"));
                mahasiswa.setEmail(rs.getString("email"));
                mahasiswa.setNama(rs.getString("nama"));

                mahasiswa.setKelas(kelasDAO.getKelasById(mahasiswa.getIdKelas()));
                mahasiswa.setProdi(prodiDAO.getProdiById(mahasiswa.getIdProdi()));
                mahasiswa.setSemester(semesterDAO.getSemesterById(mahasiswa.getIdSemester()));

                mahasiswaList.add(mahasiswa);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua mahasiswa: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return mahasiswaList;
    }
    
    //Memperbarui data Mahasiswa di database.
    public void updateMahasiswa(Mahasiswa mahasiswa) {
        String sql = "UPDATE mahasiswa SET id_kelas = ?, id_prodi = ?, id_semester = ?, nim = ?, no_HP = ?, email = ?, nama = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, mahasiswa.getIdKelas());
            pstmt.setInt(2, mahasiswa.getIdProdi());
            pstmt.setInt(3, mahasiswa.getIdSemester());
            pstmt.setString(4, mahasiswa.getNim());
            pstmt.setString(5, mahasiswa.getNoHp());
            pstmt.setString(6, mahasiswa.getEmail());
            pstmt.setString(7, mahasiswa.getNama());
            pstmt.setInt(8, mahasiswa.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Mahasiswa berhasil diperbarui: " + mahasiswa.getNama());
            } else {
                System.out.println("Tidak ada mahasiswa dengan ID: " + mahasiswa.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui mahasiswa: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
    //Menghapus data Mahasiswa dari database berdasarkan ID.
    public void deleteMahasiswa(int id) {
        String sql = "DELETE FROM mahasiswa WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Mahasiswa dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada mahasiswa dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus mahasiswa: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}