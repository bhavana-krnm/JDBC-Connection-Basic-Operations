package TrainingInstitute;

import java.util.*;

import TrainingInstitute.Model.*;
import TrainingInstitute.Service.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            InstituteService service = new InstituteService();

            System.out.println("1. Insert Student");
            System.out.println("2. Insert Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student by ID");
            System.out.println("7. Update Student Details");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Students with Course Names");
            System.out.println("10. Calculate Pending Fees");
            System.out.println("11. Total Amount Collected Per Course");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    service.addStudent(new Student(studentId, name, email, phone, department));
                    break;

                case 2:
                    System.out.print("Enter Course ID: ");
                    int courseId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();

                    System.out.print("Enter Course Fee: ");
                    double fee = sc.nextDouble();

                    System.out.print("Enter Duration in Months: ");
                    int duration = sc.nextInt();

                    service.addCourse(new Course(courseId, courseName, fee, duration));
                    break;

                case 3:
                    System.out.print("Enter Enrollment ID: ");
                    int enrollmentId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextInt();

                    System.out.print("Enter Course ID: ");
                    courseId = sc.nextInt();

                    System.out.print("Enter Amount Paid: ");
                    double amountPaid = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Enrollment Status: ");
                    String status = sc.nextLine();

                    service.enrollStudent(
                        new Enrollment(enrollmentId, studentId, courseId, amountPaid, status)
                    );
                    break;

                case 4:
                    service.displayStudents();
                    break;

                case 5:
                    service.displayCourses();
                    break;

                case 6:
                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextInt();
                    service.searchStudent(studentId);
                    break;

                case 7:
                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Student Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    email = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    phone = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    department = sc.nextLine();

                    service.updateStudent(
                        new Student(studentId, name, email, phone, department)
                    );
                    break;

                case 8:
                    System.out.print("Enter Student ID: ");
                    studentId = sc.nextInt();
                    service.deleteStudent(studentId);
                    break;

                case 9:
                    service.displayStudentCourses();
                    break;

                case 10:
                    service.calculatePendingFees();
                    break;

                case 11:
                    service.totalCollectedPerCourse();
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
