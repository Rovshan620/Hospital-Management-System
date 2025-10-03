import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection con;
    private Scanner scan;

    public Patient(Connection con, Scanner scan) {
        this.con = con;
        this.scan = scan;
    }

    public void addPatient() {
        System.out.println("Adding a new patient...");
        // Implementation for adding a patient
        String patientName = scan.nextLine();
        System.out.println("Add patient age ...");
        int patientAge = scan.nextInt();
        scan.nextLine(); // Consume newline
        System.out.println("Add patient gender ...");
        String patientGender = scan.nextLine();

        try {
            String query = "INSERT INTO patients (name, age,gender) values (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, patientName);
            pst.setInt(2, patientAge);
            pst.setString(3, patientGender);
            int affectedRow = pst.executeUpdate();
            if (affectedRow > 0) {
                System.out.println("Patient added successfully.");
            } else {
                System.out.println("Failed to add patient.");
            }
        } catch (SQLException e) {
            System.out.println("Error adding patient: " + e.getMessage());
        }
    }

    public void getPatient() {
        String query = "Select * from patients";
        try {
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet resultSet = pst.executeQuery();
            while (resultSet.next()) {
                System.out.println("Patient ID: " + resultSet.getInt("id"));
                System.out.println("Patient Name: " + resultSet.getString("name"));
                System.out.println("Patient Age: " + resultSet.getInt("age"));
                System.out.println("Patient Gender: " + resultSet.getString("gender"));
                System.out.println("---------------------------");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void getPatientByİd(int id) {
        String query = "Select * from patients where id = ?";
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet resultSet = pst.executeQuery();
            resultSet.next();
            System.out.println("----------------------------");
            System.out.println("Patient ID: " + resultSet.getInt("id"));
            System.out.println("Patient Name: " + resultSet.getString("name"));
            System.out.println("Patient Age: " + resultSet.getInt("age"));
            System.out.println("Patient gender: " + resultSet.getString("gender"));
            System.out.println("---------------------------");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    }
