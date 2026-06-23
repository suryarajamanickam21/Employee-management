package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    // Store Employee
    public boolean saveEmployee(Employee employee) {

        String query = "INSERT INTO employee2 VALUES (?, ?, ?)";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, employee.getEmpId());
            preparedStatement.setString(2, employee.getEmpName());
            preparedStatement.setString(3, employee.getDesignation());

            int row = preparedStatement.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Employee
    public boolean updateEmployee(Employee employee) {

        String query =
                "UPDATE employee2 SET empname=?, designation=? WHERE empid=?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setString(1, employee.getEmpName());
            preparedStatement.setString(2, employee.getDesignation());
            preparedStatement.setInt(3, employee.getEmpId());

            int row = preparedStatement.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Employee
    public boolean deleteEmployee(int empId) {

        String query = "DELETE FROM employee2 WHERE empid=?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, empId);

            int row = preparedStatement.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Fetch One Employee
    public Employee getEmployee(int empId) {

        String query = "SELECT * FROM employee2 WHERE empid=?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, empId);

            ResultSet res = preparedStatement.executeQuery();

            if (res.next()) {

                Employee employee = new Employee();

                employee.setEmpId(res.getInt("empid"));
                employee.setEmpName(res.getString("empname"));
                employee.setDesignation(res.getString("designation"));

                return employee;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Fetch All Employees
    public ArrayList<Employee> getAllEmployees() {

        String query = "SELECT * FROM employee2";

        ArrayList<Employee> al = new ArrayList<>();

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query);
             ResultSet res = preparedStatement.executeQuery()) {

            while (res.next()) {

                Employee employee = new Employee();

                employee.setEmpId(res.getInt("empid"));
                employee.setEmpName(res.getString("empname"));
                employee.setDesignation(res.getString("designation"));

                al.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return al;
    }
}