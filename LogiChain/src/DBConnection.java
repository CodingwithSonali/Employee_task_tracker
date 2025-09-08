//import java.sql.DriverManager; 
//import java.sql.SQLException;
//import java.util.logging.Level;
//import java.sql.Connection;
//import java.util.logging.Logger;
//
//public class DBConnection {
//    private Connection con;
//   // private String url = "jdbc:mysql://localhost:3306/supplychainmanagement";
//    private String url = "jdbc:mysql://localhost:3306/supplychainmanagement?createDatabaseIfNotExist=true";
//
//    private String user = "root";
//    private String pass = "root";
//
//    public Connection makeDatabase() throws SQLException {
//        try {
////            Class.forName("com.mysql.jdbc.Driver");
//        	Class.forName("com.mysql.cj.jdbc.Driver");
//
//            con = DriverManager.getConnection(url, user, pass);
//        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return con;
//    }
//}




import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {
    private Connection con;
    private String url = "jdbc:mysql://localhost:3306/supplychainmanagement?createDatabaseIfNotExist=true";
    private String user = "root";
    private String pass = "root"; // Change based on your MySQL password

    public Connection makeDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database connected successfully!");

            // Create the suppliers table if it doesn't exist
            createSuppliersTable();
            createSupplychainTable();
        } catch (ClassNotFoundException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, "MySQL JDBC Driver not found!", e);
        } catch (SQLException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, "Database connection failed!", e);
        }
        return con;
    }

    private void createSuppliersTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS suppliers ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "name VARCHAR(100) NOT NULL, "
                + "email VARCHAR(100) UNIQUE NOT NULL, "
                + "password VARCHAR(255) NOT NULL"
                + ")";

        try (Statement stmt = con.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("Checked/Created 'suppliers' table successfully.");
        } catch (SQLException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, "Table creation failed!", e);
        }
    }

    
   
	private void createSupplychainTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS supplychain ("
                + "f_id INT AUTO_INCREMENT PRIMARY KEY, "
                + "f_name VARCHAR(100) NOT NULL, "
                + "f_quantity INT NOT NULL, "
                + "f_prize DOUBLE NOT NULL"
                + ")";

        try (Statement stmt = con.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("Checked/Created 'supplychain' table successfully.");
        } catch (SQLException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, "Table creation failed!", e);
        }
    }
} 
    

