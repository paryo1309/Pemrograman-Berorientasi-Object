package Kampus.model;
public class kelas {
    private int id; 
    private String kelas; 

    // --- Constructors ---
    public kelas() {
    }

    public kelas(int id, String kelas) {
        this.id = id;
        this.kelas = kelas;
    }

    public kelas(String kelas) {
        this.kelas = kelas;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getKelas() { return kelas; }

    // --- Setters ---
    public void setId(int id) { this.id = id; }
    public void setKelas(String kelas) { this.kelas = kelas; }

    // --- toString() ---
    @Override
    public String toString() {
        return "Kelas{" +
               "id=" + id +
               ", kelas='" + kelas + '\'' +
               '}';
    }
}