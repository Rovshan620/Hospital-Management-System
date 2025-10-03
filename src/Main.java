

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
String url = "jdbc:postgresql://localhost:5432/HOSPITAL";
String username = "postgres";
String password = "123";

  Scanner scan = new Scanner(System.in);
  Connection con = null;

  try {
      con = DriverManager.getConnection(url, username, password);
      System.out.println("Connected to the database successfully.");
      Patient patient = new Patient(con , scan);
      Doctors doctors = new Doctors(con, scan);
      doctors.getDoctorById(2);


  } catch (SQLException e) {
      throw new RuntimeException(e);
  }
    }
}