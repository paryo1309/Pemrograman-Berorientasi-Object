package Kampus.model;

public class Mahasiswa {
    private int id; 
    private int idKelas;     
    private int idProdi;    
    private int idSemester;  
    private String nim;      
    private String noHp;     
    private String email;    
    private String nama;  
    private kelas kelas; 
    private Prodi prodi;
    private Semester semester;

    // --- Constructors ---
    public Mahasiswa() {
    }

    public Mahasiswa(int id, int idKelas, int idProdi, int idSemester, String nim, String noHp, String email, String nama) {
        this.id = id;
        this.idKelas = idKelas;
        this.idProdi = idProdi;
        this.idSemester = idSemester;
        this.nim = nim;
        this.noHp = noHp;
        this.email = email;
        this.nama = nama;
    }

    public Mahasiswa(int idKelas, int idProdi, int idSemester, String nim, String noHp, String email, String nama) {
        this.idKelas = idKelas;
        this.idProdi = idProdi;
        this.idSemester = idSemester;
        this.nim = nim;
        this.noHp = noHp;
        this.email = email;
        this.nama = nama;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public int getIdKelas() { 
        return idKelas; 
    }
    public int getIdProdi() { 
        return idProdi; 
    }
    public int getIdSemester() { 
        return idSemester; 
    }
    public String getNim() { 
        return nim; 
    }
    public String getNoHp() { 
        return noHp; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getNama() { 
        return nama; 
    }
    public kelas getKelas() { 
        return kelas; 
    } 
    public Prodi getProdi() { 
        return prodi; 
    }
    public Semester getSemester() { 
        return semester; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setIdKelas(int idKelas) { 
        this.idKelas = idKelas; 
    }
    public void setIdProdi(int idProdi) { 
        this.idProdi = idProdi; 
    }
    public void setIdSemester(int idSemester) { 
        this.idSemester = idSemester; 
    }
    public void setNim(String nim) { 
        this.nim = nim; 
    }
    public void setNoHp(String noHp) { 
        this.noHp = noHp; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    public void setKelas(kelas kelas) { 
        this.kelas = kelas; 
    }
    public void setProdi(Prodi prodi) { 
        this.prodi = prodi; 
    }
    public void setSemester(Semester semester) { 
        this.semester = semester; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Mahasiswa{" +
               "id=" + id +
               ", idKelas=" + idKelas +
               ", idProdi=" + idProdi +
               ", idSemester=" + idSemester +
               ", nim='" + nim + '\'' +
               ", nama='" + nama + '\'' +
               ", email='" + (email != null ? email : "NULL") + '\'' +
               ", noHp='" + (noHp != null ? noHp : "NULL") + '\'' +
               (prodi != null ? ", prodiNama=" + prodi.getNamaProdi() : "") + // Menampilkan nama prodi jika objek prodi ada
               '}';
    }
}