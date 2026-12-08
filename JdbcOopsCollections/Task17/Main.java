package JdbcOopsCollections.Task17;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        try {
            ArrayList<Student> students = service.getStudents();

            System.out.println("1. Display All Students");
            System.out.println("2. Search Students by Department");
            System.out.println("3. Find Student with Highest Marks");
            System.out.println("4. Insert New Student");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                for(Student s : students) {
                    s.display();
                }

            } else if(choice == 2) {
                sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                service.searchDepartment(students, department);

            } else if(choice == 3) {
                service.highestMarks(students);

            } else if(choice == 4) {
                sc.nextLine();

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(name, department, marks);
                service.addStudent(s);

                students = service.getStudents();

                System.out.println("Updated Student Records:");
                for(Student st : students) {
                    st.display();
                }
            }

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
