// Q) Write a Java program using JDBC to perform Create, Read, Update and Delete 
// operations on an SQLite Student table.

package Jdbc_Connectivity;

import java.sql.*;

public class sqLiteCRUD {
    static String url = "jdbc:sqlite:Jdbc_Connectivity/student.db";

    public static void main(String[] args) throws ClassNotFoundException {

        try {
            // Load the JDBC Driver
            Class.forName("org.sqlite.JDBC");

            try (Connection con = DriverManager.getConnection(url)) {
                System.out.println("Connected to Database!");
                
                // Create Table
                try (Statement st = con.createStatement()) {
                    st.execute("CREATE TABLE IF NOT EXISTS Student (" +
                            "id INT PRIMARY_KEY, " +
                            "name TEXT NOT NULL, " +
                            "marks INTEGER " +
                            ");");

                    // resets the exisiting data
                    st.executeUpdate("DELETE FROM Student");
                }

                String insert = "INSERT OR IGNORE INTO Student (id, name, marks) " +
                        "VALUES (?,?,?)";

                // Insert
                try (PreparedStatement ps = con.prepareStatement(insert)) {
                    // first row
                    ps.setInt(1, 101);
                    ps.setString(2, "Rohith");
                    ps.setInt(3, 85);
                    ps.executeUpdate(); // updates to database the above data

                    // second row
                    ps.setInt(1, 102);
                    ps.setString(2, "Varun");
                    ps.setInt(3, 79);
                    ps.executeUpdate(); // updates to database the above data
                }

                System.out.println("Records Inserted.");

                // Read
                System.out.println("\nStudent records:");

                displayStudents(con);

                // Update
                String update = "UPDATE Student SET marks = ? WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(update)) {
                    ps.setInt(1, 85);
                    ps.setInt(2, 101);

                    int rows = ps.executeUpdate();

                    System.out.println(rows + " record updated");
                }

                // Delete
                String delete = "DELETE FROM Student WHERE id = ?";

                try (PreparedStatement ps = con.prepareStatement(delete)) {
                    ps.setInt(1, 102);
                    int row = ps.executeUpdate();

                    System.out.println(row + " record deleted");
                }

                System.out.println("\nFinal Students Records : ");
                displayStudents(con);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void displayStudents(Connection con) throws SQLException {
        String sql = "SELECT * FROM Student";
        System.out.println("\nId\tName\tMarks");
        System.out.println("--------------------");
        try (Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String marks = rs.getString("marks");

                System.out.println(id + "\t" + name + "\t" + marks);
            }
        }
    }
}
