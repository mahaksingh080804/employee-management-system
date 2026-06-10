package employeecrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeOperation {

    public static void addEmployee(int id, String name, int salary) {
        String sql =
                "INSERT INTO employee VALUES(?,?,?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, salary);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully");
            } else {
                System.out.println("Employee Not Added");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void viewEmployees() {
        String sql =
                "SELECT * FROM employee";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {
                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                int salary = rs.getInt("salary");

                System.out.println(
                        id + " " +
                                name + " " +
                                salary
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateEmployee(int id, String name, int salary) {
        String sql =
                "UPDATE employee " +
                        "SET employee_name= ?, salary= ? " +
                        "WHERE employee_id= ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, name);
            ps.setInt(2, salary);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(
                        "Employee Updated Successfully"
                );
            } else {
                System.out.println(
                        "Employee Not Found"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteEmployee(int id) {
        String sql =
                "DELETE FROM employee " +
                        "WHERE employee_id=?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setInt(1,id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Employee Deleted Successfully"
                );
            } else {
                System.out.println(
                        "Employee Not Found"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
