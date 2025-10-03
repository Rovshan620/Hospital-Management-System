import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Appointment {

    private Connection con;
    private Scanner scan ;

    Appointment(Connection con,Scanner scan){
        this.con=con;
        this.scan=scan;
    }

    public void addAppointment(){

        System.out.println("");

      String query = "INSERT INTO appointments(patient_id,doctor_id,appointment_id) values(?,?,?) ";




    }

}
