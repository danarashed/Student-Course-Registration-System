
import java.util.ArrayList;

public class CourseManager {
 private ArrayList <Course> Courses= new ArrayList<>();
public void addCourse(Course course) { 
for (Course course1: Courses){
 if(course.getCourseID().equals(course1.getCourseID())){
     System.out.println("already exist");
     return;  
 }
}
Courses.add(course);
System.out.println("Course added");
}
public void removeCourse(String courseID) {
    for (Course course1 : Courses) {
        if (course1.getCourseID().equals(courseID)) {
            Courses.remove(course1);
            System.out.println("Course removed");
            return;}}
    System.out.println("Course not found");}
 public Course findCourseByID(String courseID) {
        for (Course course1 : Courses) {
            if (course1.getCourseID().equals(courseID)) {
                return course1; }}
        return null;
    }
public void AvailableCourse(){
    if (Courses.isEmpty())
        System.out.println("No courses available");
    for(Course course1 : Courses)
        course1.courseInfo();}}
