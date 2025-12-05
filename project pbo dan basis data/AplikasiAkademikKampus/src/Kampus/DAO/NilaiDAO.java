package Kampus.DAO;

import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah;
import Kampus.model.Nilai;
import Kampus.model.Semester;
import Kampus.KoneksiBD; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class NilaiDAO {

    private MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
    private MataKuliahDAO mataKuliahDAO = new MataKuliahDAO();
    private SemesterDAO semesterDAO = new SemesterDAO();

    public Nilai addNilai(Nilai nilai) {
        String sql = "INSERT INTO nilai (id_mk, id_mahasiswa, id_semester, nilai_abjad, nilai_angka) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, nilai.getIdMk());
            pstmt.setInt(2, nilai.getIdMahasiswa());
            pstmt.setInt(3, nilai.getIdSemester());
            pstmt.setString(4, nilai.getNilaiAbjad());
            pstmt.setBigDecimal(5, nilai.getNilaiAngka());
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    nilai.setId(rs.getInt(1));
                    System.out.println("Nilai berhasil ditambahkan dengan ID: " + nilai.getId());
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal menambahkan nilai: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return nilai;
    }

    //Mengambil data Nilai berdasarkan ID.
    //Mengembalikan objek Nilai, atau null jika tidak ditemukan.
    public Nilai getNilaiById(int id) {
        String sql = "SELECT * FROM nilai WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Nilai nilai = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                nilai = new Nilai();
                nilai.setId(rs.getInt("ID"));
                nilai.setIdMk(rs.getInt("id_mk"));
                nilai.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                nilai.setIdSemester(rs.getInt("id_semester"));
                nilai.setNilaiAbjad(rs.getString("nilai_abjad"));
                nilai.setNilaiAngka(rs.getBigDecimal("nilai_angka"));

                nilai.setMahasiswa(mahasiswaDAO.getMahasiswaById(nilai.getIdMahasiswa()));
                nilai.setMataKuliah(mataKuliahDAO.getMataKuliahById(nilai.getIdMk()));
                nilai.setSemester(semesterDAO.getSemesterById(nilai.getIdSemester()));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan nilai berdasarkan ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return nilai;
    }

    public List<Nilai> getNilaiByMahasiswaId(int idMahasiswa) {
        List<Nilai> nilaiList = new ArrayList<>();
        String sql = "SELECT * FROM nilai WHERE id_mahasiswa = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idMahasiswa);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Nilai nilai = new Nilai();
                nilai.setId(rs.getInt("ID"));
                nilai.setNilaiAngka(rs.getBigDecimal("nilai_angka"));
                nilai.setNilaiAbjad(rs.getString("nilai_abjad"));
                nilai.setIdMk(rs.getInt("id_mk"));
                nilai.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                nilai.setIdSemester(rs.getInt("id_semester"));

                nilai.setMataKuliah(mataKuliahDAO.getMataKuliahById(nilai.getIdMk()));
                nilai.setSemester(semesterDAO.getSemesterById(nilai.getIdSemester()));
                nilaiList.add(nilai);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan nilai untuk mahasiswa ID " + idMahasiswa + ": " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return nilaiList;
    }

    //Mengambil semua data Nilai dari database.
    //Mengembalikan daftar objek Nilai.
    public List<Nilai> getAllNilai() {
        List<Nilai> nilaiList = new ArrayList<>();
        String sql = "SELECT * FROM nilai";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Nilai nilai = new Nilai();
                nilai.setId(rs.getInt("ID"));
                nilai.setNilaiAngka(rs.getBigDecimal("nilai_angka"));
                nilai.setNilaiAbjad(rs.getString("nilai_abjad"));
                nilai.setIdMk(rs.getInt("id_mk"));
                nilai.setIdMahasiswa(rs.getInt("id_mahasiswa"));
                nilai.setIdSemester(rs.getInt("id_semester"));

                nilai.setMahasiswa(mahasiswaDAO.getMahasiswaById(nilai.getIdMahasiswa()));
                nilai.setMataKuliah(mataKuliahDAO.getMataKuliahById(nilai.getIdMk()));
                nilai.setSemester(semesterDAO.getSemesterById(nilai.getIdSemester()));

                nilaiList.add(nilai);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mendapatkan semua nilai: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(rs, pstmt, conn); 
        }
        return nilaiList;
    }

    //Memperbarui data Nilai di database.    
    public void updateNilai(Nilai nilai) {
        String sql = "UPDATE nilai SET id_mk = ?, id_mahasiswa = ?, id_semester = ?, nilai_abjad = ?, nilai_angka = ? WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, nilai.getIdMk());
            pstmt.setInt(2, nilai.getIdMahasiswa());
            pstmt.setInt(3, nilai.getIdSemester());
            pstmt.setString(4, nilai.getNilaiAbjad());
            pstmt.setBigDecimal(5, nilai.getNilaiAngka());
            pstmt.setInt(6, nilai.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Nilai berhasil diperbarui untuk ID: " + nilai.getId());
            } else {
                System.out.println("Tidak ada nilai dengan ID: " + nilai.getId() + " yang ditemukan untuk diperbarui.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal memperbarui nilai: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
    //Menghapus data Nilai dari database berdasarkan ID.
    public void deleteNilai(int id) {
        String sql = "DELETE FROM nilai WHERE ID = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = KoneksiBD.getKoneksiBD(); 
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Nilai dengan ID " + id + " berhasil dihapus.");
            } else {
                System.out.println("Tidak ada nilai dengan ID " + id + " yang ditemukan untuk dihapus.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menghapus nilai: " + e.getMessage());
            e.printStackTrace();
        } finally {
            KoneksiBD.closeResources(null, pstmt, conn); 
        }
    }
}