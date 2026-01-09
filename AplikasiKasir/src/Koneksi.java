import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    public static Connection configDB() {
        try {
            // Pastikan path ini benar
            String url = "jdbc:sqlite:toko_kita.db"; 
            Connection conn = DriverManager.getConnection(url);
            return conn;
        } catch (Exception e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
            return null;
        }
    }
}