import java.util.ArrayList;

public class Student {

    private String studentId;
    private String name;
    private String contactInfo;
    private ArrayList<Course> registeredCourses;

    // Constructor
    public Student(String studentId, String name, String contactInfo) {

        this.studentId = validateStudentId(studentId);
        this.name = validateName(name);
        this.contactInfo = validateContactInfo(contactInfo);
        this.registeredCourses = new ArrayList<>();
    }

    // Validate Student ID
    private String validateStudentId(String studentId) {

        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student ID cannot be empty."
            );
        }

        return studentId.trim();
    }

    // Validate student name
    private String validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty."
            );
        }

        return name.trim().replaceAll("\\s+", " ");
    }

    // Validate contact information
    private String validateContactInfo(String contactInfo) {

        if (contactInfo == null || contactInfo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Contact information cannot be empty."
            );
        }

        return contactInfo.trim();
    }

    // Getters
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public ArrayList<Course> getRegisteredCourses() {
        return registeredCourses;
    }

    // Check if the student is already registered in a course
    public boolean isRegisteredForCourse(String courseId) {

        if (courseId == null) {
            return false;
        }

        for (Course course : registeredCourses) {
            if (course.getCourseID().equalsIgnoreCase(courseId.trim())) {
                return true;
            }
        }

        return false;
    }

    // Register a course for the student
    public boolean addCourse(Course course) {

        if (course == null || isRegisteredForCourse(course.getCourseID())) {
            return false;
        }

        registeredCourses.add(course);
        return true;
    }

    // Display student information
    public void displayInfo() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Contact: " + contactInfo);
    }
}