package bg.dentalclinic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    // Update SERVER and INSTANCE to match your SQL Server installation.
    private static final String URL =
        "jdbc:sqlserver://localhost:1433;databaseName=DentalClinicDB;encrypt=true;trustServerCertificate=true";
    private static final String USER = "YOUR_SQL_USERNAME";
    private static final String PASSWORD = "YOUR_SQL_PASSWORD";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
