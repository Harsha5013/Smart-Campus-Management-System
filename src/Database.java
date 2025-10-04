import java.sql.*;

class Database {
    private Connection conn;

    public Database() throws Exception {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/campusdb", "root", "HARSHA1234VARDHAN");
    }

    public void addStudent(int id, String name) throws Exception {
        String query = "INSERT INTO students (student_id, name) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);    // your input id
        ps.setString(2, name);

        ps.executeUpdate();
        System.out.println("Student added to DB: " + name);
    }
}
