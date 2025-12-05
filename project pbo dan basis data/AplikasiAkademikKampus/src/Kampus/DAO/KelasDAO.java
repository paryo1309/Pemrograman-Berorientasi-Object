package Kampus.DAO;
import Kampus.model.kelas; 
import Kampus.KoneksiBD; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class KelasDAO {
    public kelas addKelas(kelas kelas) {
        String sql = "INSERT INTO kelas (kelas) VALUES (?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); //  KoneksiBD 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, kelas.getKelas());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    kelas.setId(rs.getInt(1));
                    System.out.println("Kelas berhasil ditambahkan dengan ID: " + kelas.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan kelas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn);
        }
        return kelas;
    }

    //Mengambil data kelas berdasarkan ID.
    //Mengembalikan objek kelas, atau null jika tidak ditemukan.
    public kelas getKelasById(int id) {
        String sql = "SELECT * FROM kelas WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        kelas kelas = null; 

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                kelas = new kelas();
                kelas.setId(rs.getInt("ID"));
                kelas.setKelas(rs.getString("kelas"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan kelas berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return kelas;
    }

    //Mengambil semua data kelas dari database.
    //Mengembalikan daftar objek kelas.
    public List<kelas> getAllKelas() {
        List<kelas> kelasList = new ArrayList<>(); 
        String sql = "SELECT * FROM kelas";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                kelas kelas = new kelas(); 
                kelas.setId(rs.getInt("ID"));
                kelas.setKelas(rs.getString("kelas"));
                kelasList.add(kelas);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua kelas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return kelasList;
    }

    //Memperbarui data kelas di database.    
    public void updateKelas(kelas kelas) {
        String sql = "UPDATE kelas SET kelas = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kelas.getKelas());
            pstmt.setInt(2, kelas.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Kelas berhasil diperbarui: " + kelas.getKelas());
            } else {
                System.out.println("Tidak ada kelas dengan ID: " + kelas.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui kelas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
    //Menghapus data kelas dari database berdasarkan ID.
    public void deleteKelas(int id) {
        String sql = "DELETE FROM kelas WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Kelas dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada kelas dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus kelas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}