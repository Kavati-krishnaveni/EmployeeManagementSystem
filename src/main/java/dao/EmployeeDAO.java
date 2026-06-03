package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBConnection;

public class EmployeeDAO {

    // ================= ADD EMPLOYEE =================
    public boolean addEmployee(Employee e) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO employee1(name,email,password,designation,salary) VALUES (?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getPassword());
            ps.setString(4, e.getDesignation());
            ps.setDouble(5, e.getSalary());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    // ================= VALIDATE LOGIN =================
    public boolean validateEmployee(String email, String password) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM employee1 WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= GET ALL =================
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM employee1";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee e = new Employee();

                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setEmail(rs.getString("email"));
                e.setDesignation(rs.getString("designation"));
                e.setSalary(rs.getDouble("salary"));

                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= DELETE =================
    public boolean deleteEmployee(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM employee1 WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}