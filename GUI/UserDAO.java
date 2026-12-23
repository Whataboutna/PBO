import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/db_pbo_zodiac";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Default XAMPP kosong

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insertUser(String nama, Date tanggalLahir, String zodiak) throws SQLException {
        String sql = "INSERT INTO users (nama, tanggal_lahir, zodiak) VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, nama);
                stmt.setDate(2, tanggalLahir);
                stmt.setString(3, zodiak);
                stmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    // READ dengan ResultSet
    public List<String> getAllUsers() throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, nama, tanggal_lahir, zodiak FROM users";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                Date tgl = rs.getDate("tanggal_lahir");
                String zodiak = rs.getString("zodiak");
                list.add(id + " | " + nama + " | " + tgl + " | " + zodiak);
            }
        }
        return list;
    }

    // UPDATE dengan Transaction & PreparedStatement
    public void updateUser(int id, String nama, Date tanggalLahir, String zodiak) throws SQLException {
        String sql = "UPDATE users SET nama = ?, tanggal_lahir = ?, zodiak = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, nama);
                stmt.setDate(2, tanggalLahir);
                stmt.setString(3, zodiak);
                stmt.setInt(4, id);
                stmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    // DELETE dengan Transaction & PreparedStatement
    public void deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        Connection conn = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
}