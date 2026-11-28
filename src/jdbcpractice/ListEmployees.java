package jdbcpractice;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Prints every employee's name and salary. */
public class ListEmployees {

    public static void main(String[] args) {
        String sql = "SELECT name, salary FROM employee ORDER BY name";
        try (Connection con = Db.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-20s %10s%n", "Name", "Salary");
            while (rs.next()) {
                System.out.printf("%-20s %10d%n", rs.getString("name"), rs.getInt("salary"));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
