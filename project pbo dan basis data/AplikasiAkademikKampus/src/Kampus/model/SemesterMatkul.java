package Kampus.model;
public class SemesterMatkul {
    private int id; 
    private int idMk;  
    private int idSemester; 
    private MataKuliah mataKuliah;
    private Semester semester;

    // --- Constructors ---
    public SemesterMatkul() {
    }

    public SemesterMatkul(int id, int idMk, int idSemester) {
        this.id = id;
        this.idMk = idMk;
        this.idSemester = idSemester;
    }

    public SemesterMatkul(int idMk, int idSemester) {
        this.idMk = idMk;
        this.idSemester = idSemester;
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
    public void setIdMk(int idMk) { 
        this.idMk = idMk; 
    }
    public void setIdSemester(int idSemester) { 
        this.idSemester = idSemester; 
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
        return "SemesterMatkul{" +
               "id=" + id +
               ", idMk=" + idMk +
               ", idSemester=" + idSemester +
               (mataKuliah != null ? ", mataKuliahNama=" + mataKuliah.getMatkul() : "") +
               (semester != null ? ", semesterNama=" + semester.getSemester() : "") +
               '}';
    }
}