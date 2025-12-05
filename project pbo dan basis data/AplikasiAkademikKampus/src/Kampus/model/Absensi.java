package Kampus.model;

import java.time.LocalDate; 

public class Absensi {
    private int id; 
    private int idDosen;      
    private int idMahasiswa;  
    private int idMk;         
    private String status;   
    private LocalDate tanggalAbsensi; 
    private Dosen dosen;
    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah; 

    // --- Constructors ---
    public Absensi() {
        // Default constructor
    }

    // Constructor dengan ID 
    public Absensi(int id, int idDosen, int idMahasiswa, int idMk, String status, LocalDate tanggalAbsensi) {
        this.id = id; 
        this.idDosen = idDosen;
        this.idMahasiswa = idMahasiswa;
        this.idMk = idMk;
        this.status = status;
        this.tanggalAbsensi = tanggalAbsensi;
    }

    // Constructor tanpa ID 
    public Absensi(int idDosen, int idMahasiswa, int idMk, String status, LocalDate tanggalAbsensi) {
        this.idDosen = idDosen;
        this.idMahasiswa = idMahasiswa;
        this.idMk = idMk;
        this.status = status;
        this.tanggalAbsensi = tanggalAbsensi;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    } 
    public int getIdDosen() { 
        return idDosen; 
    }
    public int getIdMahasiswa() { 
        return idMahasiswa; 
    }
    public int getIdMk() { 
        return idMk; 
    }
    public String getStatus() { 
        return status; 
    }
    public LocalDate getTanggalAbsensi() { 
        return tanggalAbsensi; 
    }
    public Dosen getDosen() { 
        return dosen; 
    }
    public Mahasiswa getMahasiswa() { 
        return mahasiswa; 
    }
    public MataKuliah getMataKuliah() { 
        return mataKuliah; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    } 
    public void setIdDosen(int idDosen) { 
        this.idDosen = idDosen; 
    }
    public void setIdMahasiswa(int idMahasiswa) { 
        this.idMahasiswa = idMahasiswa; 
    }
    public void setIdMk(int idMk) { 
        this.idMk = idMk; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }
    public void setTanggalAbsensi(LocalDate tanggalAbsensi) { 
        this.tanggalAbsensi = tanggalAbsensi; 
    }
    public void setDosen(Dosen dosen) { 
        this.dosen = dosen; 
    }
    public void setMahasiswa(Mahasiswa mahasiswa) { 
        this.mahasiswa = mahasiswa; 
    }
    public void setMataKuliah(MataKuliah mataKuliah) { 
        this.mataKuliah = mataKuliah; 
    }

    // --- toString() untuk Representasi String Objek (membantu debugging) ---
    @Override
    public String toString() {
        return "Absensi{" +
               "id=" + id +
               ", idDosen=" + idDosen +
               ", idMahasiswa=" + idMahasiswa +
               ", idMk=" + idMk +
               ", status='" + status + '\'' +
               ", tanggalAbsensi=" + tanggalAbsensi +
               (mahasiswa != null ? ", mahasiswaNama=" + mahasiswa.getNama() : "") +
               (mataKuliah != null ? ", mataKuliahNama=" + mataKuliah.getMatkul() : "") +
               '}';
    }
}