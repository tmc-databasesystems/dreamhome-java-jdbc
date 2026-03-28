import java.sql.*;

public class JDBCExample {

    public static void main(String[] args) {
        // JDBC connection string for MySQL
        String url = "jdbc:mysql://localhost:3306/dreamhome";
        String username = System.getenv("DB_USER");     
        String password = System.getenv("DB_PASSWORD");

        // SQL query
        String query = "SELECT * FROM Staff";

        try (
            // Connect to MySQL
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
        ) {
            // Print column values
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            System.out.println("Staff table:");
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + "  ");
                }
                System.out.println();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}