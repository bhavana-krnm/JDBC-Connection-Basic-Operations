package JdbcOopsCollections.Task16;

public class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws Exception {
        dao.insertEmployee(e);
    }

    public void showEmployees() throws Exception {
        dao.displayEmployees();
    }

    public void findEmployee(int id) throws Exception {
        dao.searchEmployee(id);
    }

    public void changeSalary(int id, double salary) throws Exception {
        if(salary > 0)
            dao.updateSalary(id, salary);
        else
            System.out.println("Invalid Salary");
    }

    public void removeEmployee(int id) throws Exception {
        dao.deleteEmployee(id);
    }
}