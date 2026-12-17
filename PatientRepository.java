package bg.dentalclinic;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientRepository {
    public List<Patient> findAll() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT PatientId, FirstName, LastName, Phone, Email FROM Patients ORDER BY PatientId";
        try (Connection c = Database.connect(); PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) patients.add(new Patient(rs.getInt("PatientId"),
                rs.getString("FirstName"), rs.getString("LastName"),
                rs.getString("Phone"), rs.getString("Email")));
        }
        return patients;
    }

    public void insert(String first, String last, String phone, String email) throws SQLException {
        String sql = "INSERT INTO Patients (FirstName, LastName, Phone, Email) VALUES (?, ?, ?, ?)";
        try (Connection c = Database.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, first); ps.setString(2, last); ps.setString(3, phone); ps.setString(4, email);
            ps.executeUpdate();
        }
    }

    public void update(int id, String first, String last, String phone, String email) throws SQLException {
        String sql = "UPDATE Patients SET FirstName=?, LastName=?, Phone=?, Email=? WHERE PatientId=?";
        try (Connection c = Database.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, first); ps.setString(2, last); ps.setString(3, phone);
            ps.setString(4, email); ps.setInt(5, id); ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Database.connect(); PreparedStatement ps =
             c.prepareStatement("DELETE FROM Patients WHERE PatientId=?")) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }
}
