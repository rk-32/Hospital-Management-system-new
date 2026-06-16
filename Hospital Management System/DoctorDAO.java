package dao;
import model.Doctor;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DoctorDAO {

    public static void addDoctor(Doctor doctor) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO doctor (full_name, dob, phone, email, role, specialty) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getDob());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setString(5, doctor.getRole());
            ps.setString(6, doctor.getSpecialty());

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}