package com.jdbc.app;

import java.sql.*;

public class EmployeeDAO {

    // CREATE
    public void addEmployee(int id, String name, String dept, double salary) {
        String sql = "INSERT INTO employee VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setDouble(4, salary);
            ps.executeUpdate();

            System.out.println("Employee added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewEmployees() {
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID  NAME  DEPARTMENT  SALARY");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "   " +
                    rs.getString("name") + "   " +
                    rs.getString("department") + "   " +
                    rs.getDouble("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateSalary(int id, double salary) {
        String sql = "UPDATE employee SET salary=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee salary updated");
            else
                System.out.println("Employee not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
