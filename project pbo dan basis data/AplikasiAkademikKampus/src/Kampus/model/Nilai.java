package Kampus.model;

import java.math.BigDecimal; // Digunakan untuk tipe data DECIMAL di SQL

public class Nilai {
    private int id; 
    private int idMk;         
    private int idMahasiswa;  
    private int idSemester;   
    private String nilaiAbjad; 
    private BigDecimal nilaiAngka; 

    private MataKuliah mataKuliah;
    private Mahasiswa mahasiswa;
    private Semester semester;

    // --- Constructors ---
    public Nilai() {
    }

    public Nilai(int id, int idMk, int idMahasiswa, int idSemester, String nilaiAbjad, BigDecimal nilaiAngka) {
        this.id = id;
        this.idMk = idMk;
        this.idMahasiswa = idMahasiswa;
        this.idSemester = idSemester;
        this.nilaiAbjad = nilaiAbjad;
        this.nilaiAngka = nilaiAngka;
    }

    public Nilai(int idMk, int idMahasiswa, int idSemester, String nilaiAbjad, BigDecimal nilaiAngka) {
        this.idMk = idMk;
        this.idMahasiswa = idMahasiswa;
        this.idSemester = idSemester;
        this.nilaiAbjad = nilaiAbjad;
        this.nilaiAngka = nilaiAngka;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public int getIdMk() { 
        return idMk; 
    }
    public int getIdMahasiswa() { 
        return idMahasiswa; 
    }
    public int getIdSemester() { 
        return idSemester; 
    }
    public String getNilaiAbjad() { 
        return nilaiAbjad; 
    }
    public BigDecimal getNilaiAngka() { 
        return nilaiAngka; 
    }
    public MataKuliah getMataKuliah() { 
        return mataKuliah; 
    }
    public Mahasiswa getMahasiswa() { 
        return mahasiswa; 
    }
    public Semester getSemester() { 
        return semester; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setIdMk(int idMk) { 
        this.idMk = idMk; 
    }
    public void setIdMahasiswa(int idMahasiswa) { 
        this.idMahasiswa = idMahasiswa; 
    }
    public void setIdSemester(int idSemester) { 
        this.idSemester = idSemester; 
    }
    public void setNilaiAbjad(String nilaiAbjad) { 
        this.nilaiAbjad = nilaiAbjad; 
    }
    public void setNilaiAngka(BigDecimal nilaiAngka) { 
        this.nilaiAngka = nilaiAngka; 
    }
    public void setMataKuliah(MataKuliah mataKuliah) { 
        this.mataKuliah = mataKuliah; 
    }
    public void setMahasiswa(Mahasiswa mahasiswa) { 
        this.mahasiswa = mahasiswa; 
    }
    public void setSemester(Semester semester) { 
        this.semester = semester; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Nilai{" +
               "id=" + id +
               ", idMk=" + idMk +
               ", idMahasiswa=" + idMahasiswa +
               ", idSemester=" + idSemester +
               ", nilaiAbjad='" + (nilaiAbjad != null ? nilaiAbjad : "NULL") + '\'' +
               ", nilaiAngka=" + (nilaiAngka != null ? nilaiAngka : "NULL") +
               (mahasiswa != null ? ", mahasiswaNama=" + mahasiswa.getNama() : "") +
               (mataKuliah != null ? ", mataKuliahNama=" + mataKuliah.getMatkul() : "") +
               '}';
    }
}