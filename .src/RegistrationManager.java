import java.util.ArrayList;
import java.util.Scanner;

public class RegistrationManager {

    private StudentManager studentManager;
    private CourseManager courseManager;
    private Scanner scanner;

    // Constructor
    public RegistrationManager(StudentManager studentManager, CourseManager courseManager) {
        this.studentManager = studentManager;
        this.courseManager = courseManager;
        this.scanner = new Scanner(System.in);
    }

    // Register a student in a course
    public void registerStudentInCourse() {

        // 1. Ask for the student ID
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        // 2. Search for the student in the students list
        Student student = studentManager.findStudentById(studentId);

        // 3. Ask for the course ID
        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine();

        // 4. Search for the course in the courses list
        Course course = courseManager.findCourseByID(courseId);

        // 5. Make sure both the student and the course exist
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        // 6. Make sure the student is not already registered in this course
        if (student.isRegisteredForCourse(course.getCourseID())) {
            System.out.println("Student is already registered in this course!");
            return;
        }

        // 7. Add the course to the student's courses list
        student.addCourse(course);
        System.out.println("Student registered in course successfully!");
    }

    // Display all courses registered by a student
    public void displayStudentCourses() {

        // 1. Ask for the student ID
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        // 2. Search for the student
        Student student = studentManager.findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        // 3. Display all courses registered by the student
        ArrayList<Course> courses = student.getRegisteredCourses();

        // 4. Show a suitable message if the student is not registered in any course
        if (courses.isEmpty()) {
            System.out.println("Student is not registered in any course!");
            return;
        }

        System.out.println("===== Courses Registered by " + student.getName() + " =====");

        for (Course course : courses) {
            course.courseInfo();
            System.out.println("------------------------");
        }
    }
}
