import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCExample {

    static final String DB_URL =
        "jdbc:mysql://localhost:3306/studentdb";

    static final String USER = "root";
    static final String PASS = "password";

    public static void main(String[] args) {

        try (Connection con =
             DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = con.createStatement()) {

            System.out.println("Inserting records into the table...");

            String sql1 = "INSERT INTO Registration VALUES " +
                          "(100, 'Lara', 'Ali', 18)";
            stmt.executeUpdate(sql1);

            String sql2 = "INSERT INTO Registration VALUES " +
                          "(101, 'Mahima', 'Padma', 25)";
            stmt.executeUpdate(sql2);

            String sql3 = "INSERT INTO Registration VALUES " +
                          "(102, 'Zaid', 'Khan', 30)";
            stmt.executeUpdate(sql3);

            String sql4 = "INSERT INTO Registration VALUES " +
                          "(103, 'Sunil', 'Mohit', 28)";
            stmt.executeUpdate(sql4);

            System.out.println("Inserted records into the table...");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
