package jdbcpractice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Mini project: look up a user's role (e.g. Teaching Assistant, Student) by ID with a prepared statement. */
public class UserTypeLookup {

    public static String getUserType(String userId) throws SQLException {
        String sql = "SELECT userType FROM users WHERE userID = ?";
        try (Connection con = Db.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("userType") : null;
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String userId = args.length > 0 ? args[0] : "TA1002";
        String type = getUserType(userId);
        System.out.println(type == null ? "No user with ID " + userId : "User " + userId + " is: " + type);
    }
}
