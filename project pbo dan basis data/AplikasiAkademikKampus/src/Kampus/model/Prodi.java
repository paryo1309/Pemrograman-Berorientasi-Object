
package Kampus.model;


public class Prodi {
    private int id;
    private String namaProdi; 

    // --- Constructors ---
    public Prodi() {
    }

    public Prodi(int id, String namaProdi) {
        this.id = id;
        this.namaProdi = namaProdi;
    }

    public Prodi(String namaProdi) {
        this.namaProdi = namaProdi;
    }

    // --- Getters ---
    public int getId() { 
        return id; }
    public String getNamaProdi() { 
        return namaProdi; }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setNamaProdi(String namaProdi) { 
        this.namaProdi = namaProdi; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Prodi{" +
               "id=" + id +
               ", namaProdi='" + namaProdi + '\'' +
               '}';
    }
}