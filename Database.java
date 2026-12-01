import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/employee_management_db";
        String username = "root";
        String password = "Lalitha@2006";

        return DriverManager.getConnection(url, username, password);
    }
}