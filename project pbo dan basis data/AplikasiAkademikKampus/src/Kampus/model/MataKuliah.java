package Kampus.model;
public class MataKuliah {
    private int id; 
    private String matkul; 
    private String sks; 

    public MataKuliah() {
    }

    public MataKuliah(int id, String matkul, String sks) {
        this.id = id;
        this.matkul = matkul;
        this.sks = sks;
    }

    public MataKuliah(String matkul, String sks) {
        this.matkul = matkul;
        this.sks = sks;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public String getMatkul() { 
        return matkul; 
    }
    public String getSks() { 
        return sks; 
    } 

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setMatkul(String matkul) { this.matkul = matkul; }
    public void setSks(String sks) { this.sks = sks; } // Setter menerima String

    // --- toString() ---
    @Override
    public String toString() {
        return "MataKuliah{" +
               "id=" + id +
               ", matkul='" + matkul + '\'' +
               ", sks='" + sks + '\'' +
               '}';
    }
}