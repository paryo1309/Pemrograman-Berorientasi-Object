package Kampus.DAO;

import Kampus.model.Dosen;
import Kampus.KoneksiBD; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DosenDAO {

    public Dosen addDosen(Dosen dosen) {
        String sql = "INSERT INTO dosen (nama, NIDN, email, no_HP) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, dosen.getNama());
            pstmt.setString(2, dosen.getNIDN());
            pstmt.setString(3, dosen.getEmail());
            pstmt.setString(4, dosen.getNoHp());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    dosen.setId(rs.getInt(1));
                    System.out.println("Dosen berhasil ditambahkan dengan ID: " + dosen.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan dosen: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return dosen;
    }

    ///Mengambil data Dosen berdasarkan ID.
    //Mengembalikan objek Dosen, atau null jika tidak ditemukan.
    public Dosen getDosenById(int id) {
        String sql = "SELECT * FROM dosen WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Dosen dosen = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                dosen = new Dosen();
                dosen.setId(rs.getInt("ID"));
                dosen.setNama(rs.getString("nama"));
                dosen.setNIDN(rs.getString("NIDN"));
                dosen.setEmail(rs.getString("email"));
                dosen.setNoHp(rs.getString("no_HP"));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan dosen berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return dosen;
    }

    //Mengambil semua data Dosen dari database.
    //Mengembalikan daftar objek Dosen.
    public List<Dosen> getAllDosen() {
        List<Dosen> dosenList = new ArrayList<>();
        String sql = "SELECT * FROM dosen";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Dosen dosen = new Dosen();
                dosen.setId(rs.getInt("ID"));
                dosen.setNama(rs.getString("nama"));
                dosen.setNIDN(rs.getString("NIDN"));
                dosen.setEmail(rs.getString("email"));
                dosen.setNoHp(rs.getString("no_HP"));
                dosenList.add(dosen);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua dosen: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return dosenList;
    }

    // Memperbarui data Dosen di database.
    public void updateDosen(Dosen dosen) {
        String sql = "UPDATE dosen SET nama = ?, NIDN = ?, email = ?, no_HP = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, dosen.getNama());
            pstmt.setString(2, dosen.getNIDN());
            pstmt.setString(3, dosen.getEmail());
            pstmt.setString(4, dosen.getNoHp());
            pstmt.setInt(5, dosen.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Dosen berhasil diperbarui: " + dosen.getNama());
            } else {
                System.out.println("Tidak ada dosen dengan ID: " + dosen.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui dosen: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); // Menggunakan KoneksiBD
        }
    }

    //Menghapus data Dosen dari database berdasarkan ID.
    public void deleteDosen(int id) {
        String sql = "DELETE FROM dosen WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Dosen dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada dosen dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus dosen: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); // Menggunakan KoneksiBD
        }
    }
}