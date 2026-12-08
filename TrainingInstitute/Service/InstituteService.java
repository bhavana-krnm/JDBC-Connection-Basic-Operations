package TrainingInstitute.Service;

import java.util.ArrayList;
import java.util.HashMap;

import TrainingInstitute.DAO.*;
import TrainingInstitute.Model.*;

public class InstituteService {

    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private ArrayList<Student> students;
    private HashMap<Integer, Course> courses;

    public InstituteService() throws Exception {
        refreshStudents();
        refreshCourses();
    }

    public void refreshStudents() throws Exception {
        students = studentDAO.getAllStudents();
    }

    public void refreshCourses() throws Exception {
        courses = courseDAO.getAllCourses();
    }

    public void displayStudents() throws Exception {
        refreshStudents();

        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    public void displayCourses() throws Exception {
        refreshCourses();

        if (courses.isEmpty()) {
            System.out.println("No Courses Found");
            return;
        }

        for (Course c : courses.values()) {
            c.display();
        }
    }

    public void searchStudent(int id) throws Exception {
        if (!studentDAO.searchStudent(id)) {
            System.out.println("Student Not Found");
        }
    }

    public void addStudent(Student s) throws Exception {
        if (studentDAO.insertStudent(s)) {
            refreshStudents();
            System.out.println("Student Added Successfully");
        }
    }

    public void addCourse(Course c) throws Exception {
        if (courseDAO.insertCourse(c)) {
            refreshCourses();
            System.out.println("Course Added Successfully");
        }
    }

    public void updateStudent(Student s) throws Exception {
        if (studentDAO.updateStudent(s)) {
            refreshStudents();
            System.out.println("Student Updated Successfully");
        } else {
            System.out.println("Student Not Found");
        }
    }

    public void deleteStudent(int id) throws Exception {
        if (studentDAO.deleteStudent(id)) {
            refreshStudents();
            System.out.println("Student Deleted Successfully");
        } else {
            System.out.println("Student Not Found");
        }
    }

    public void enrollStudent(Enrollment e) throws Exception {
        if (enrollmentDAO.enrollStudent(e)) {
            System.out.println("Enrollment Successful");
        }
    }

    public void displayStudentCourses() throws Exception {
        enrollmentDAO.displayStudentCourses();
    }

    public void calculatePendingFees() throws Exception {
        enrollmentDAO.calculatePendingFees();
    }

    public void totalCollectedPerCourse() throws Exception {
        enrollmentDAO.totalCollectedPerCourse();
    }
}
