package Kampus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; 
import java.sql.ResultSet;  
import java.sql.SQLException;

public class KoneksiBD {
    private static String driverName = "com.mysql.jdbc.Driver"; // Koneksi ke MySQL 
    private static String jdbc = "jdbc:mysql://";
    private static String host = "localhost:"; // IP Anda
    private static String port = "3306/"; // port mysql
    private static String database = "project"; // nama database
    private static String url = "jdbc:mysql://localhost:3306/project"; // URL 
    private static String username = "root"; // Username default mysql
    private static String password = "";
    
    
    public static Connection getKoneksiBD() {
        Connection connection = null; // Deklarasi variabel connection
    try {
        // Memuat driver JDBC
        Class.forName(driverName);
        connection = DriverManager.getConnection(url, username, password);
        System.out.println("Koneksi database berhasil!");
    } catch (SQLException e) {
        System.err.println("Gagal terhubung ke database: " + e.getMessage());
        e.printStackTrace();
        // Melempar RuntimeException agar aplikasi berhenti jika koneksi gagal
        throw new RuntimeException("Gagal terhubung ke database", e);
    } catch (ClassNotFoundException e) {
        System.err.println("JDBC Driver (" + driverName + ") tidak ditemukan. Pastikan sudah ada di classpath Anda.");
        e.printStackTrace();
        throw new RuntimeException("JDBC Driver tidak ditemukan", e);
    }
    return connection;
}

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Koneksi database ditutup."); 
            } catch (SQLException e) {
                System.err.println("Gagal menutup koneksi database: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void closeResources(ResultSet rs, PreparedStatement pstmt, Connection conn) {
        try {
            if (rs != null) rs.close(); // Tutup ResultSet jika tidak null
            if (pstmt != null) pstmt.close(); // Tutup PreparedStatement jika tidak null
            if (conn != null) conn.close(); // Tutup Connection terakhir jika tidak null
        } catch (SQLException e) {
            System.err.println("Gagal menutup sumber daya database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
}

