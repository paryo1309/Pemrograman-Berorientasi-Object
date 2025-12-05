package Kampus.model;
public class MahasiswaAmbilMatkul {
    private int id; 
    private int idMahasiswa; 
    private int idMk;        
    private int idSemester;  
    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah;
    private Semester semester;

    // --- Constructors ---
    public MahasiswaAmbilMatkul() {
    }

    public MahasiswaAmbilMatkul(int id, int idMahasiswa, int idMk, int idSemester) {
        this.id = id;
        this.idMahasiswa = idMahasiswa;
        this.idMk = idMk;
        this.idSemester = idSemester;
    }

    public MahasiswaAmbilMatkul(int idMahasiswa, int idMk, int idSemester) {
        this.idMahasiswa = idMahasiswa;
        this.idMk = idMk;
        this.idSemester = idSemester;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public int getIdMahasiswa() { 
        return idMahasiswa; 
    }
    public int getIdMk() { 
        return idMk; 
    }
    public int getIdSemester() { 
        return idSemester; 
    }
    public Mahasiswa getMahasiswa() { 
        return mahasiswa; 
    }
    public MataKuliah getMataKuliah() { 
        return mataKuliah; 
    }
    public Semester getSemester() { 
        return semester; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setIdMahasiswa(int idMahasiswa) { 
        this.idMahasiswa = idMahasiswa; 
    }
    public void setIdMk(int idMk) { 
        this.idMk = idMk; 
    }
    public void setIdSemester(int idSemester) { 
        this.idSemester = idSemester; 
    }
    public void setMahasiswa(Mahasiswa mahasiswa) { 
        this.mahasiswa = mahasiswa; 
    }
    public void setMataKuliah(MataKuliah mataKuliah) { 
        this.mataKuliah = mataKuliah; 
    }
    public void setSemester(Semester semester) { 
        this.semester = semester; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "MahasiswaAmbilMatkul{" +
               "id=" + id +
               ", idMahasiswa=" + idMahasiswa +
               ", idMk=" + idMk +
               ", idSemester=" + idSemester +
               (mahasiswa != null ? ", mahasiswaNama=" + mahasiswa.getNama() : "") +
               (mataKuliah != null ? ", mataKuliahNama=" + mataKuliah.getMatkul() : "") +
               (semester != null ? ", semesterNama=" + semester.getSemester() : "") +
               '}';
    }
}