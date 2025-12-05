package Kampus.model;

import java.time.LocalTime; 
public class Jadwal {
    private int id; 
    private int idMk;         
    private int idSemester;   
    private int idDosen;      
    private String hari;    
    private LocalTime jamMulai;    
    private LocalTime jamSelesai;  
    private MataKuliah mataKuliah;
    private Semester semester;
    private Dosen dosen;

    // --- Constructors ---
    public Jadwal() {
    }

    public Jadwal(int id, int idMk, int idSemester, int idDosen, String hari, LocalTime jamMulai, LocalTime jamSelesai) {
        this.id = id;
        this.idMk = idMk;
        this.idSemester = idSemester;
        this.idDosen = idDosen;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public Jadwal(int idMk, int idSemester, int idDosen, String hari, LocalTime jamMulai, LocalTime jamSelesai) {
        this.idMk = idMk;
        this.idSemester = idSemester;
        this.idDosen = idDosen;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public int getIdMk() { 
        return idMk; 
    }
    public int getIdSemester() { 
        return idSemester; 
    }
    public int getIdDosen() { 
        return idDosen; 
    }
    public String getHari() { 
        return hari; 
    }
    public LocalTime getJamMulai() { 
        return jamMulai; 
    }
    public LocalTime getJamSelesai() { 
        return jamSelesai; 
    }
    public MataKuliah getMataKuliah() { 
        return mataKuliah; 
    }
    public Semester getSemester() { 
        return semester; 
    }
    public Dosen getDosen() { 
        return dosen; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setIdMk(int idMk) { 
        this.idMk = idMk; 
    }
    public void setIdSemester(int idSemester) { 
        this.idSemester = idSemester; 
    }
    public void setIdDosen(int idDosen) { 
        this.idDosen = idDosen; 
    }
    public void setHari(String hari) { 
        this.hari = hari; 
    }
    public void setJamMulai(LocalTime jamMulai) { 
        this.jamMulai = jamMulai; 
    }
    public void setJamSelesai(LocalTime jamSelesai) { 
        this.jamSelesai = jamSelesai; 
    }
    public void setMataKuliah(MataKuliah mataKuliah) { 
        this.mataKuliah = mataKuliah; 
    }
    public void setSemester(Semester semester) { 
        this.semester = semester; 
    }
    public void setDosen(Dosen dosen) { 
        this.dosen = dosen; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Jadwal{" +
               "id=" + id +
               ", idMk=" + idMk +
               ", idSemester=" + idSemester +
               ", idDosen=" + idDosen +
               ", hari='" + hari + '\'' +
               ", jamMulai=" + jamMulai +
               ", jamSelesai=" + jamSelesai +
               (mataKuliah != null ? ", mataKuliahNama=" + mataKuliah.getMatkul() : "") +
               (dosen != null ? ", dosenNama=" + dosen.getNama() : "") +
               '}';
    }
}