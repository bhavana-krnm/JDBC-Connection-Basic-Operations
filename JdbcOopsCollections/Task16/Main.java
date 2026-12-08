package JdbcOopsCollections.Task16;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        try {
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                Employee e = new Employee(name, designation, department, salary);
                service.addEmployee(e);

            } else if(choice == 2) {
                service.showEmployees();

            } else if(choice == 3) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                service.findEmployee(id);

            } else if(choice == 4) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                service.changeSalary(id, salary);

            } else if(choice == 5) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                service.removeEmployee(id);
            }

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}