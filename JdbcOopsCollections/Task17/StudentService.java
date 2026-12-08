package JdbcOopsCollections.Task17;

import java.util.ArrayList;

public class StudentService {
    StudentDAO dao = new StudentDAO();

    public ArrayList<Student> getStudents() throws Exception {
        return dao.getAllStudents();
    }

    public void addStudent(Student s) throws Exception {
        dao.insertStudent(s);
    }

    public void searchDepartment(ArrayList<Student> students, String department) {
        boolean found = false;

        for(Student s : students) {
            if(s.getDepartment().equalsIgnoreCase(department)) {
                s.display();
                found = true;
            }
        }

        if(!found)
            System.out.println("No Students Found");
    }

    public void highestMarks(ArrayList<Student> students) {
        if(students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        Student highest = students.get(0);

        for(Student s : students) {
            if(s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        System.out.println("Student with Highest Marks:");
        highest.display();
    }
}