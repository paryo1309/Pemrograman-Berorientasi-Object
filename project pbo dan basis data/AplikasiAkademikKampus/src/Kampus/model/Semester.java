package Kampus.model;

public class Semester {
    private int id; 
    private String semester; 

    // --- Constructors ---
    public Semester() {
    }

    public Semester(int id, String semester) {
        this.id = id;
        this.semester = semester;
    }

    public Semester(String semester) {
        this.semester = semester;
    }

    // --- Getters ---
    public int getId() { 
        return id; 
    }
    public String getSemester() { 
        return semester; 
    }

    // --- Setters ---
    public void setId(int id) { 
        this.id = id; 
    }
    public void setSemester(String semester) { 
        this.semester = semester; 
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Semester{" +
               "id=" + id +
               ", semester='" + semester + '\'' +
               '}';
    }
}