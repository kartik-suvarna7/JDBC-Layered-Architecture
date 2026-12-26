import java.sql.*;
public class StudentDao {
    private static String url = "jdbc:mysql://localhost:3306/student_db";
    private static String username = "";
    private static String password = "";

   private static void handleSqlException(String action, SQLException e) {
        if (e.getErrorCode() == 1062) {
            System.out.println("Error while " + action + ": A student with that ID or email already exists.");
        } else {
            System.out.println("Database error while " + action + ": " + e.getMessage());
        }
    }
    public static int addStudent(int id, String first, String last, int age, String course, String email) {
        String query = "INSERT INTO students" + "(Student_Id,First_Name,Last_Name,Age,Course,Email)" + " VALUES(?,?,?,?,?,?)";
        try (
                Connection conn = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.setString(2, first);
            ps.setString(3, last);
            ps.setInt(4, age);
            ps.setString(5, course);
            ps.setString(6, email);

            int rows = ps.executeUpdate();
            return rows;
        } catch (SQLException e) {
            handleSqlException("adding student", e);
        }
        return 0;
    }
    public static ResultSet displayStudent() {
        String query = "SELECT * FROM students";
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            return rs;
        }catch (SQLException e) {
            handleSqlException("retrieving students", e);
        }
        return null;
    }
    public static ResultSet searchStudent(int id) {
        String query = "SELECT * FROM students WHERE student_id=?";
        try {Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs1 = ps.executeQuery();
            return rs1;
        } catch (SQLException e) {
            handleSqlException("searching student by ID", e);
        }
        return null;
    }
    public static int updateStudentEmail(int id, String email) {
        String query = "UPDATE students SET email=? WHERE Student_Id=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            return rows;

        } catch (SQLException e) {
            handleSqlException("updating student email", e);
        }
        return 0;
    }
    public static int deleteStudent(int id) {
        String query = "DELETE FROM students WHERE Student_ID=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows;
        } catch (SQLException e) {
            handleSqlException("deleting student", e);
        }
        return 0;
    }
}