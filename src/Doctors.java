import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {

    private Connection con;
    private Scanner scan;

    public Doctors(Connection con,Scanner scan){
        this.con=con;
        this.scan=scan;
    }

    public void addDoctor(){
        System.out.println("Adding new doctor... ");
        // Implementation for adding a doctor
        String doctorName = scan.nextLine();
        System.out.println("Add doctor specialty...");
        String doctorSpecialty = scan.nextLine();

        try{
            String query = "Insert into doctors (name, specialization) values (?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, doctorName);
            pst.setString(2, doctorSpecialty);
            int affectedRow = pst.executeUpdate();
            if(affectedRow>0){
                System.out.println("Doctor added successfully.");
            }else{
                System.out.println("Failed to add doctor.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public void getDoctors(){
        String query = "Select * from doctors";

        try {
            PreparedStatement preparedStatement = con.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                System.out.println("Doctor ID: " + resultSet.getInt("id"));
                System.out.println("Doctor Name: " + resultSet.getString("name"));
                System.out.println("Doctor Specialization: " + resultSet.getString("specialization"));
                System.out.println("---------------------------");

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void getDoctorById(int id){
        String query = "Select * from doctors where  id = ?";
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1,id);
            ResultSet resultSet = pst.executeQuery();
            resultSet.next();
            System.out.println("----------------------------------------");
            System.out.println("Doctor ID: " + resultSet.getInt("id"));
            System.out.println("Doctor Name: " + resultSet.getString("name"));
            System.out.println("Doctor Specialization: " + resultSet.getString("specialization"));
            System.out.println("----------------------------------------");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
