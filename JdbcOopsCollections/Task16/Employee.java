package JdbcOopsCollections.Task16;

public class Employee {
    private int employeeId;
    private String employeeName;
    private String designation;
    private String department;
    private double salary;

    public Employee(int employeeId, String employeeName, String designation, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public Employee(String employeeName, String designation, String department, double salary) {
        this.employeeName = employeeName;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void display() {
        System.out.println(employeeId + " " + employeeName + " " + designation + " " + department + " " + salary);
    }
}