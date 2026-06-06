import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres",  // ← MUDE AQUI
                "postgres",
                "root"
            );
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver não encontrado!");
        }
    }
}