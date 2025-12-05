package Kampus.DAO;

import Kampus.model.MataKuliah; 
import Kampus.KoneksiBD; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
public class MataKuliahDAO {
    public MataKuliah addMataKuliah(MataKuliah mataKuliah) {
        String sql = "INSERT INTO mata_kuliah (matkul, sks) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD();
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, mataKuliah.getMatkul());
            pstmt.setString(2, mataKuliah.getSks());
            int affectedRows = pstmt.executeUpdate();


            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    mataKuliah.setId(rs.getInt(1));
                    System.out.println("MataKuliah berhasil ditambahkan dengan ID: " + mataKuliah.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan MataKuliah: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn);
        }
        return mataKuliah;
    }

    //Mengambil data MataKuliah berdasarkan ID.
    //Mengembalikan objek MataKulaih, atau null jika tidak ditemukan.
    public MataKuliah getMataKuliahById(int id) { 
        String sql = "SELECT * FROM mata_kuliah WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        MataKuliah mataKuliah = null;

        try {
            conn = KoneksiBD.getKoneksiBD();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mataKuliah = new MataKuliah();
                mataKuliah.setId(rs.getInt("ID"));
                mataKuliah.setMatkul(rs.getString("matkul"));
                mataKuliah.setSks(rs.getString("sks"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan MataKuliah berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn);
        }
        return mataKuliah;
    }
    //Mengambil semua data MataKuliah dari database.
    //Mengembalikan daftar objek Kuliah.
     public List<MataKuliah> getAllMataKuliah() {
        List<MataKuliah> mataKuliahList = new ArrayList<>();
        String sql = "SELECT * FROM mata_kuliah";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                MataKuliah mataKuliah = new MataKuliah();
                mataKuliah.setId(rs.getInt("ID"));
                mataKuliah.setMatkul(rs.getString("matkul"));
                mataKuliah.setSks(rs.getString("sks"));
                mataKuliahList.add(mataKuliah);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua MataKuliah: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return mataKuliahList;
    }

         //Memperbarui data MataKuliah di database.
    public void updateMataKuliah(MataKuliah mataKuliah) {
        String sql = "UPDATE mata_kuliah SET matkul = ?, sks = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, mataKuliah.getMatkul());
            pstmt.setString(2, mataKuliah.getSks());
            pstmt.setInt(3, mataKuliah.getId());


            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("MataKuliah berhasil diperbarui: " + mataKuliah.getMatkul());
            } else {
                System.out.println("Tidak ada MataKuliah dengan ID: " + mataKuliah.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui MataKuliah: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
    //Menghapus data MataKuliah dari database berdasarkan ID.
    public void deleteMataKuliah(int id) {
        String sql = "DELETE FROM mata_kuliah WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("MataKuliah dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada MataKuliah dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus MataKuliah: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn);
        }
    }
    
}
