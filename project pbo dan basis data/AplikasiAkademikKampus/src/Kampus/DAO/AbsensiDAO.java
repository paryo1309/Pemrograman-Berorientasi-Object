package Kampus.DAO;

import Kampus.model.Absensi;
import Kampus.model.Dosen;
import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah; 
import Kampus.KoneksiBD; 

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AbsensiDAO {
    private DosenDAO dosenDAO = new DosenDAO();
    private MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
    private MataKuliahDAO mataKuliahDAO = new MataKuliahDAO();
 
    public Absensi addAbsensi(Absensi absensi) {
        // Query SQL untuk menyisipkan data absensi
        String sql = "INSERT INTO absensi (id_dosen, id_mahasiswa, id_mk, status, tanggal_absensi) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        // Menggunakan try-with-resources untuk memastikan Connection, PreparedStatement, dan ResultSet
        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD dan metode getKoneksiBD()
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            // Mengatur parameter untuk PreparedStatement sesuai dengan data objek Absensi
            pstmt.setInt(1, absensi.getIdDosen());
            pstmt.setInt(2, absensi.getIdMahasiswa());
            pstmt.setInt(3, absensi.getIdMk());
            pstmt.setString(4, absensi.getStatus());
            pstmt.setDate(5, Date.valueOf(absensi.getTanggalAbsensi()));

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    absensi.setId(rs.getInt(1));
                    System.out.println("Absensi berhasil ditambahkan dengan ID: " + absensi.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan absensi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD.closeResources()
        }
        return absensi;
    }

    //Mengambil data Absensi berdasarkan ID.
    //Mengembalikan objek Absensi, atau null jika tidak ditemukan.
    public Absensi getAbsensiById(int id) {
        String sql = "SELECT * FROM absensi WHERE ID = ?";// Query SQL untuk mencari berdasarkan ID
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Absensi absensi = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                absensi = new Absensi();
                absensi.setId(rs.getInt("ID"));
                absensi.setIdDosen(rs.getInt("id_dosen"));
                absensi.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                absensi.setIdMk(rs.getInt("id_mk"));
                absensi.setStatus(rs.getString("status"));
                absensi.setTanggalAbsensi(rs.getDate("tanggal_absensi").toLocalDate());

                // Eager loading: Mengambil objek Dosen, Mahasiswa, MataKuliah terkait
                absensi.setDosen(dosenDAO.getDosenById(absensi.getIdDosen()));
                absensi.setMahasiswa(mahasiswaDAO.getMahasiswaById(absensi.getIdMahasiswa()));
                absensi.setMataKuliah(mataKuliahDAO.getMataKuliahById(absensi.getIdMk()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan absensi berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return absensi;
    }

    //Mengambil semua data Absensi dari database.
    //Mengembalikan daftar objek Absensi.
    public List<Absensi> getAllAbsensi() {
        List<Absensi> absensiList = new ArrayList<>();
        String sql = "SELECT * FROM absensi";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Absensi absensi = new Absensi();
                absensi.setId(rs.getInt("ID"));
                absensi.setIdDosen(rs.getInt("id_dosen"));
                absensi.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                absensi.setIdMk(rs.getInt("id_mk"));
                absensi.setStatus(rs.getString("status"));
                absensi.setTanggalAbsensi(rs.getDate("tanggal_absensi").toLocalDate());

                // Eager loading: Mengambil objek terkait
                absensi.setDosen(dosenDAO.getDosenById(absensi.getIdDosen()));
                absensi.setMahasiswa(mahasiswaDAO.getMahasiswaById(absensi.getIdMahasiswa()));
                absensi.setMataKuliah(mataKuliahDAO.getMataKuliahById(absensi.getIdMk()));

                absensiList.add(absensi);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua absensi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return absensiList;
    }

    //Mengambil data Absensi berdasarkan ID Mahasiswa.
    //Mengembalikan daftar objek Absensi.
    public List<Absensi> getAbsensiByMahasiswaId(int idMahasiswa) {
        List<Absensi> absensiList = new ArrayList<>();
        String sql = "SELECT * FROM absensi WHERE id_mahasiswa = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idMahasiswa);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Absensi absensi = new Absensi();
                absensi.setId(rs.getInt("ID"));
                absensi.setStatus(rs.getString("status"));
                absensi.setTanggalAbsensi(rs.getDate("tanggal_absensi").toLocalDate());
                absensi.setIdDosen(rs.getInt("id_dosen"));
                absensi.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                absensi.setIdMk(rs.getInt("id_mk"));

                // Eager loading: Mengambil objek terkait
                absensi.setMataKuliah(mataKuliahDAO.getMataKuliahById(absensi.getIdMk()));
                absensi.setDosen(dosenDAO.getDosenById(absensi.getIdDosen()));
                absensiList.add(absensi);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan absensi untuk mahasiswa ID " + idMahasiswa + ": " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); // Menggunakan KoneksiBD
        }
        return absensiList;
    }

    //Memperbarui data Absensi di database.
    public void updateAbsensi(Absensi absensi) {
        String sql = "UPDATE absensi SET id_dosen = ?, id_mahasiswa = ?, id_mk = ?, status = ?, tanggal_absensi = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, absensi.getIdDosen());
            pstmt.setInt(2, absensi.getIdMahasiswa());
            pstmt.setInt(3, absensi.getIdMk());
            pstmt.setString(4, absensi.getStatus());
            pstmt.setDate(5, Date.valueOf(absensi.getTanggalAbsensi()));
            pstmt.setInt(6, absensi.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Absensi berhasil diperbarui untuk ID: " + absensi.getId());
            } else {
                System.out.println("Tidak ada absensi dengan ID: " + absensi.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui absensi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); // Menggunakan KoneksiBD
        }
    }

    //Menghapus data Absensi dari database berdasarkan ID.
    public void deleteAbsensi(int id) {
        String sql = "DELETE FROM absensi WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); // Menggunakan KoneksiBD
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Absensi dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada absensi dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus absensi: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); // Menggunakan KoneksiBD
        }
    }
}