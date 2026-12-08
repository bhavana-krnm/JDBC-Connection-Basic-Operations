package JdbcOopsCollections.Task16;

import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO employees(employee_name,designation,department,salary) VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, e.getEmployeeName());
        ps.setString(2, e.getDesignation());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());

        ps.executeUpdate();

        System.out.println("Employee Inserted Successfully");
        con.close();
    }

    public void displayEmployees() throws Exception {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while(rs.next()) {
            Employee e = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("designation"),
                rs.getString("department"),
                rs.getDouble("salary")
            );

            e.display();
        }

        con.close();
    }

    public void searchEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            Employee e = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("designation"),
                rs.getString("department"),
                rs.getDouble("salary")
            );

            e.display();
        } else {
            System.out.println("Employee Not Found");
        }

        con.close();
    }

    public void updateSalary(int id, double salary) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE employees SET salary=? WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if(result > 0)
            System.out.println("Salary Updated Successfully");
        else
            System.out.println("Employee Not Found");

        con.close();
    }

    public void deleteEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM employees WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if(result > 0)
            System.out.println("Employee Deleted Successfully");
        else
            System.out.println("Employee Not Found");

        con.close();
    }
}