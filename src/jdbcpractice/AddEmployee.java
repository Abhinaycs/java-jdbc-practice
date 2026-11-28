package jdbcpractice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

/** Reads an employee from the keyboard and inserts it with a prepared statement. */
public class AddEmployee {

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Name: ");
            String name = in.next();
            System.out.print("ID: ");
            int id = in.nextInt();
            System.out.print("Salary: ");
            int salary = in.nextInt();

            String sql = "INSERT INTO employee (name, id, salary) VALUES (?, ?, ?)";
            try (Connection con = Db.connect();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setInt(2, id);
                ps.setInt(3, salary);
                System.out.println(ps.executeUpdate() == 1 ? "Employee added." : "Employee was not added.");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("ID and salary must be whole numbers.");
        }
    }
}
