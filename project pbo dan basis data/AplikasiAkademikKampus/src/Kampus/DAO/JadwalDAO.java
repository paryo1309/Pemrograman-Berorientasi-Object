package Kampus.DAO;
import Kampus.model.Dosen;
import Kampus.model.Jadwal;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;
import Kampus.KoneksiBD;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class JadwalDAO {
    private DosenDAO dosenDAO = new DosenDAO();
    private MataKuliahDAO mataKuliahDAO = new MataKuliahDAO();
    private SemesterDAO semesterDAO = new SemesterDAO();

    public Jadwal addJadwal(Jadwal jadwal) {
        String sql = "INSERT INTO jadwal (id_mk, id_semester, id_dosen, hari, jam_mulai, jam_selesai) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD();
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, jadwal.getIdMk());
            pstmt.setInt(2, jadwal.getIdSemester());
            pstmt.setInt(3, jadwal.getIdDosen());
            pstmt.setString(4, jadwal.getHari());
            pstmt.setTime(5, Time.valueOf(jadwal.getJamMulai()));
            pstmt.setTime(6, Time.valueOf(jadwal.getJamSelesai()));
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    jadwal.setId(rs.getInt(1));
                    System.out.println("Jadwal berhasil ditambahkan dengan ID: " + jadwal.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan jadwal: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return jadwal;
    }
    //Mengambil data Jadwal berdasarkan ID.
    //Mengembalikan objek Jadwal, atau null jika tidak ditemukan.
    public Jadwal getJadwalById(int id) {
        String sql = "SELECT * FROM jadwal WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Jadwal jadwal = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                jadwal = new Jadwal();
                jadwal.setId(rs.getInt("ID"));
                jadwal.setIdMk(rs.getInt("id_mk"));
                jadwal.setIdSemester(rs.getInt("id_semester"));
                jadwal.setIdDosen(rs.getInt("id_dosen"));
                jadwal.setHari(rs.getString("hari"));
                jadwal.setJamMulai(rs.getTime("jam_mulai").toLocalTime());
                jadwal.setJamSelesai(rs.getTime("jam_selesai").toLocalTime());

                // Eager loading: Mengambil objek terkait
                jadwal.setMataKuliah(mataKuliahDAO.getMataKuliahById(jadwal.getIdMk()));
                jadwal.setDosen(dosenDAO.getDosenById(jadwal.getIdDosen()));
                jadwal.setSemester(semesterDAO.getSemesterById(jadwal.getIdSemester()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan jadwal berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn);
        }
        return jadwal;
    }

    //Mengambil semua data Jadwal dari database.
    //Mengembalikan daftar objek Jadwal.
    public List<Jadwal> getAllJadwal() {
        List<Jadwal> jadwalList = new ArrayList<>();
        String sql = "SELECT * FROM jadwal";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Jadwal jadwal = new Jadwal();
                jadwal.setId(rs.getInt("ID"));
                jadwal.setIdMk(rs.getInt("id_mk"));
                jadwal.setIdSemester(rs.getInt("id_semester"));
                jadwal.setIdDosen(rs.getInt("id_dosen"));
                jadwal.setHari(rs.getString("hari"));
                jadwal.setJamMulai(rs.getTime("jam_mulai").toLocalTime());
                jadwal.setJamSelesai(rs.getTime("jam_selesai").toLocalTime());

                // Eager loading: Mengambil objek terkait
                jadwal.setMataKuliah(mataKuliahDAO.getMataKuliahById(jadwal.getIdMk()));
                jadwal.setDosen(dosenDAO.getDosenById(jadwal.getIdDosen()));
                jadwal.setSemester(semesterDAO.getSemesterById(jadwal.getIdSemester()));

                jadwalList.add(jadwal);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua jadwal: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return jadwalList;
    }

    //Memperbarui data Jadwal di database.
    public void updateJadwal(Jadwal jadwal) {
        String sql = "UPDATE jadwal SET id_mk = ?, id_semester = ?, id_dosen = ?, hari = ?, jam_mulai = ?, jam_selesai = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, jadwal.getIdMk());
            pstmt.setInt(2, jadwal.getIdSemester());
            pstmt.setInt(3, jadwal.getIdDosen());
            pstmt.setString(4, jadwal.getHari());
            pstmt.setTime(5, Time.valueOf(jadwal.getJamMulai()));
            pstmt.setTime(6, Time.valueOf(jadwal.getJamSelesai()));
            pstmt.setInt(7, jadwal.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Jadwal berhasil diperbarui: " + jadwal.getId());
            } else {
                System.out.println("Tidak ada jadwal dengan ID: " + jadwal.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui jadwal: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
    //Menghapus data Jadwal dari database berdasarkan ID.
    public void deleteJadwal(int id) {
        String sql = "DELETE FROM jadwal WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Jadwal dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada jadwal dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus jadwal: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}