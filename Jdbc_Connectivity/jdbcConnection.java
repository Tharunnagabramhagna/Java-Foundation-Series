package Jdbc_Connectivity;

import java.sql.*;

public class jdbcConnection {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:sqlite:Jdbc_Connectivity/college.db";

        // IF NOT EXISTS --> creates table only if it doesn't exist
        // PRIMARY KEY --> Used to ignore duplicate (in this case, duplicate id's)
        String sqlQuery1 = "CREATE TABLE IF NOT EXISTS Student ("
                + "id INTEGER PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "branch TEXT"
                + ");";

        try {
            Class.forName("org.sqlite.JDBC"); // not required for modern jdbc drivers

            Connection con = DriverManager.getConnection(url);

            System.out.println("Connected to SQLite!");

            // st --> used to send sql commands to the database
            Statement st = con.createStatement();

            // execute(sql) --> Can run ANY SQL query (SELECT, INSERT, CREATE, etc.)
            // Returns boolean: true if result is a ResultSet, false otherwise
            st.execute(sqlQuery1);

            System.out.println("Student Table is Created Successfully!");

            // executeUpdate(sql) --> Runs only DDL/DML queries (CREATE, INSERT, UPDATE,
            // DELETE)
            // Returns int: number of rows affected (0 for CREATE TABLE)
            // IGNORE --> prevents duplicates for multiple runs
            st.executeUpdate("INSERT OR IGNORE INTO Student (id, name, branch) "
                    + "VALUES (699, 'Tharun', 'CSE'), (576, 'Bhargav', 'CSE') ");

            // It represents a temporary tabular result set
            ResultSet rs = st.executeQuery("SELECT * FROM Student"); // Read Data from database

            // rs.next() --> Moves the ResultSet cursor forward by one row (returns false
            // when no rows remain)
            // in this case, it is the column data
            // getString("label_name") --> gets the data from database
            System.out.println("\nTabular Data inside Student Database : ");
            System.out.println("\nID\tName\tBranch");
            System.out.println("------------------------");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String branch = rs.getString("branch");
                System.out.println(id + "\t" + name + "\t" + branch);
            }

            // Update the database data
            st.executeUpdate("UPDATE Student SET branch = 'EEE' WHERE id = 699;");

            // re-initialize the resultset
            rs = st.executeQuery("SELECT branch FROM Student");

            System.out.println("\nUpdated Tabular Data of Branches : \n");
            int i = 0;
            while (rs.next()) {
                System.out.println("Branch of person-" + (i + 1) + " : " + rs.getString("branch"));
                i++;
            }

            // delete the data from database
            st.executeUpdate("DELETE FROM Student WHERE id = 576;");

            rs = st.executeQuery("SELECT * FROM Student");

            System.out.println("\nUpdated Tabular Data with one row deletion : \n");
            System.out.println("Id\tName\tBranch");
            System.out.println("----------------------");
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String branch = rs.getString("branch");
                System.out.println(id+ "\t" +name+ "\t" +branch);
            }   

            // close them in order
            rs.close();
            st.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}