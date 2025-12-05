package Kampus.DAO;

import Kampus.model.Prodi;
import Kampus.KoneksiBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdiDAO {
    public Prodi addProdi(Prodi prodi) {
        String sql = "INSERT INTO prodi (nama_prodi) VALUES (?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, prodi.getNamaProdi());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    prodi.setId(rs.getInt(1));
                    System.out.println("Prodi berhasil ditambahkan dengan ID: " + prodi.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan prodi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return prodi;
    }

    //Mengambil data Prodi berdasarkan ID.
    //Mengembalikan objek Prodi, atau null jika tidak ditemukan.
    public Prodi getProdiById(int id) {
        String sql = "SELECT * FROM prodi WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Prodi prodi = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                prodi = new Prodi();
                prodi.setId(rs.getInt("ID"));
                prodi.setNamaProdi(rs.getString("nama_prodi"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan prodi berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return prodi;
    }

    public Prodi getProdiByNama(String namaProdi) {
        String sql = "SELECT * FROM prodi WHERE nama_prodi = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Prodi prodi = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, namaProdi);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                prodi = new Prodi();
                prodi.setId(rs.getInt("ID"));
                prodi.setNamaProdi(rs.getString("nama_prodi"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan prodi berdasarkan nama: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return prodi;
    }

    //Mengambil semua data Prodi dari database.
    //Mengembalikan daftar objek Prodi.
    public List<Prodi> getAllProdi() {
        List<Prodi> prodiList = new ArrayList<>();
        String sql = "SELECT * FROM prodi";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Prodi prodi = new Prodi();
                prodi.setId(rs.getInt("ID"));
                prodi.setNamaProdi(rs.getString("nama_prodi"));
                prodiList.add(prodi);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua prodi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return prodiList;
    }
    //Memperbarui data Prodi di database.
    public void updateProdi(Prodi prodi) {
        String sql = "UPDATE prodi SET nama_prodi = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, prodi.getNamaProdi());
            pstmt.setInt(2, prodi.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Prodi berhasil diperbarui: " + prodi.getNamaProdi());
            } else {
                System.out.println("Tidak ada prodi dengan ID: " + prodi.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui prodi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }

    //Menghapus data Prodi dari database berdasarkan ID.
    public void deleteProdi(int id) {
        String sql = "DELETE FROM prodi WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Prodi dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada prodi dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus prodi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}