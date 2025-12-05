package Kampus.model;

public class Dosen {
    private int id; 
    private String NIDN;
    private String nama;
    private String email;
    private String noHp;

    public Dosen() {
    }

    // Constructor dengan semua atribut 
    public Dosen(int id, String NIDN, String nama, String email, String noHp) {
        this.id = id; 
        this.NIDN = NIDN;
        this.nama = nama;
        this.email = email;
        this.noHp = noHp;
    }

    // Constructor tanpa ID (untuk INSERT data baru)
    public Dosen(String NIDN, String nama, String email, String noHp) {
        this.NIDN = NIDN;
        this.nama = nama;
        this.email = email;
        this.noHp = noHp;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    } 
    public String getNIDN() { 
        return NIDN; 
    } 
    public String getNama() { 
        return nama; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getNoHp() { 
        return noHp; 
    } 

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    } 
    public void setNIDN(String NIDN) { 
        this.NIDN = NIDN; 
    } 
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setNoHp(String noHp) { 
        this.noHp = noHp; 
    } 

    @Override
    public String toString() {
        return "Dosen{" +
               "id=" + id +
               ", NIDN='" + NIDN + '\'' + // Menggunakan NIDN
               ", nama='" + nama + '\'' +
               ", email='" + (email != null ? email : "NULL") + '\'' + // Menampilkan NULL jika nullable
               ", noHp='" + (noHp != null ? noHp : "NULL") + '\'' +    // Menampilkan NULL jika nullable
               '}'; // Jangan tampilkan password di toString()
    }
}