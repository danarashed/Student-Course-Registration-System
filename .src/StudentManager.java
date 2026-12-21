import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    // Constructor
    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add a new student
    public boolean addStudent(Student student) {

        if (student == null) {
            System.out.println("Invalid student data.");
            return false;
        }

        if (findStudentById(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);
        System.out.println("Student added successfully!");
        return true;
    }

    // Search by Student ID
    public Student findStudentById(String studentId) {

        if (studentId == null || studentId.trim().isEmpty()) {
            return null;
        }

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }

        return null;
    }

    // Remove a student
    public boolean removeStudent(String studentId) {

        Student student = findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        students.remove(student);
        System.out.println("Student removed successfully!");
        return true;
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("===== Student List =====");

        for (Student student : students) {
            student.displayInfo();
            System.out.println("------------------------");
        }
    }
}