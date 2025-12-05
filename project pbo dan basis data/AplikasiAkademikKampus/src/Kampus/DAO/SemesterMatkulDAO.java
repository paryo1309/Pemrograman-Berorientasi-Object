package Kampus.DAO;

import Kampus.model.MataKuliah;
import Kampus.model.Semester;
import Kampus.model.SemesterMatkul;
import Kampus.KoneksiBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SemesterMatkulDAO {
    private MataKuliahDAO mataKuliahDAO = new MataKuliahDAO();
    private SemesterDAO semesterDAO = new SemesterDAO();

    public SemesterMatkul addSemesterMatkul(SemesterMatkul sm) {
        String sql = "INSERT INTO semester_matkul (id_mk, id_semester) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, sm.getIdMk());
            pstmt.setInt(2, sm.getIdSemester());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    sm.setId(rs.getInt(1));
                    System.out.println("SemesterMatkul berhasil ditambahkan dengan ID: " + sm.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan SemesterMatkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return sm;
    }

    public SemesterMatkul getSemesterMatkulById(int id) {
        String sql = "SELECT * FROM semester_matkul WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        SemesterMatkul sm = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                sm = new SemesterMatkul();
                sm.setId(rs.getInt("ID"));
                sm.setIdMk(rs.getInt("id_mk"));
                sm.setIdSemester(rs.getInt("id_semester"));

                sm.setMataKuliah(mataKuliahDAO.getMataKuliahById(sm.getIdMk()));
                sm.setSemester(semesterDAO.getSemesterById(sm.getIdSemester()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan SemesterMatkul berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return sm;
    }

    //Mengambil semua data SemesterMatkul dari database.
    //Mengembalikan daftar objek SemesterMatkul.
    public List<SemesterMatkul> getAllSemesterMatkul() {
        List<SemesterMatkul> smList = new ArrayList<>();
        String sql = "SELECT * FROM semester_matkul";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                SemesterMatkul sm = new SemesterMatkul();
                sm.setId(rs.getInt("ID"));
                sm.setIdMk(rs.getInt("id_mk"));
                sm.setIdSemester(rs.getInt("id_semester"));

                sm.setMataKuliah(mataKuliahDAO.getMataKuliahById(sm.getIdMk()));
                sm.setSemester(semesterDAO.getSemesterById(sm.getIdSemester()));

                smList.add(sm);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua SemesterMatkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return smList;
    }

    //Menghapus data SemesterMatkuliah dari database berdasarkan ID.
    public void deleteSemesterMatkul(int id) {
        String sql = "DELETE FROM semester_matkul WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("SemesterMatkul dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada SemesterMatkul dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus SemesterMatkul: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}