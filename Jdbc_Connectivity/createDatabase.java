package Jdbc_Connectivity;

import java.sql.*;

public class createDatabase {
    public static void main(String[] args) {
        // This is the path of the database inside the folder
        // college.db --> It is the database file
        // "jdbc:sqlite::memory:" -> To create a in-memeory database
        String url = "jdbc:sqlite:Jdbc_Connectivity/college.db";

        try {
            // Connection is the JDBC interface
            // DriveManager --> It builds the bridge
            // It asks as a bridge b/w database and java Code
            Connection con = DriverManager.getConnection(url);
            System.out.println("Database is created successfully!");
            con.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}