import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza a conexao JDBC com o banco uc11.
 */
public class conectaDAO {

    public Connection connectDB() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/uc11?useSSL=false&serverTimezone=UTC";
        return DriverManager.getConnection(url, "root", "");
    }
}
