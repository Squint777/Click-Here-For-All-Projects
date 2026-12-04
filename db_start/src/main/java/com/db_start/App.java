package com.db_start;

import java.sql.*;
import java.math.*; 
import java.util.Scanner;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String[] args)
    {
        try(Connection conn = DriverManager.getConnection("jdbc:h2:mem:test")){
            System.out.println("connection Success");  
            Scanner scanner = new Scanner(System.in);
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("CREATE TABLE student(name VARCHAR(50), id INT)");
            for(int i = 0; i < 3; i++){
                System.out.println("Enter name and id of the student");
                String name = scanner.next();
                int id = scanner.nextInt();
                PreparedStatement pstmt = conn.prepareStatement("INSERT INTO student VALUES(?, ?)");
                pstmt.setString(1, name);
                pstmt.setInt(2, id);
                pstmt.executeUpdate();
            }
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            while(rs.next()){
                System.out.println(rs.getString("name") + " " + rs.getString("id"));
            }
        }catch(SQLException sqle){
            sqle.printStackTrace();
            System.out.println("error in the connection");
        }
    }
}
