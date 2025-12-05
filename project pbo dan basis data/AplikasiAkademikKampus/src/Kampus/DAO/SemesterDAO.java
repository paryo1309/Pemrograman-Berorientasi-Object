package Kampus.DAO;

import Kampus.model.Semester;
import Kampus.KoneksiBD; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SemesterDAO {

    public Semester addSemester(Semester semester) {
        String sql = "INSERT INTO semester (semester) VALUES (?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, semester.getSemester());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    semester.setId(rs.getInt(1));
                    System.out.println("Semester berhasil ditambahkan dengan ID: " + semester.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan semester: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return semester;
    }

    //Mengambil data Semester berdasarkan ID.
    //Mengembalikan objek Semester, atau null jika tidak ditemukan.
    public Semester getSemesterById(int id) {
        String sql = "SELECT * FROM semester WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Semester semester = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                semester = new Semester();
                semester.setId(rs.getInt("ID"));
                semester.setSemester(rs.getString("semester"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semester berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return semester;
    }

    public Semester getSemesterByNama(String semesterNama) {
        String sql = "SELECT * FROM semester WHERE semester = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Semester semester = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, semesterNama);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                semester = new Semester();
                semester.setId(rs.getInt("ID"));
                semester.setSemester(rs.getString("semester"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semester berdasarkan nama: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return semester;
    }
    //Mengambil semua data Semester dari database.
    //Mengembalikan daftar objek Semester.
    public List<Semester> getAllSemester() {
        List<Semester> semesterList = new ArrayList<>();
        String sql = "SELECT * FROM semester";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Semester semester = new Semester();
                semester.setId(rs.getInt("ID"));
                semester.setSemester(rs.getString("semester"));
                semesterList.add(semester);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua semester: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return semesterList;
    }

        //Memperbarui data Semester di database.
    public void updateSemester(Semester semester) {
        String sql = "UPDATE semester SET semester = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, semester.getSemester());
            pstmt.setInt(2, semester.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Semester berhasil diperbarui: " + semester.getSemester());
            } else {
                System.out.println("Tidak ada semester dengan ID: " + semester.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui semester: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }

    //Menghapus data Semester dari database berdasarkan ID.    
    public void deleteSemester(int id) {
        String sql = "DELETE FROM semester WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Semester dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada semester dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus semester: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}