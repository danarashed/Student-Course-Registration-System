public class Course {
private String courseID, courseName;
private int creditHours;
private int capacity;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public Course(String courseID, String courseName, int creditHours, int capacity){
    this.courseID= courseID;
    this.courseName= courseName;
    this.creditHours= creditHours;
    this.capacity= capacity;
    }
    public String getCourseID(){
      return courseID;  
}
    public String getCourseName (){
     return courseName;   
    }
    public int getcreditHours(){
        return creditHours;
    }
     public int getcapacity (){
     return capacity;   
    }
    public void courseInfo(){
        System.out.println("Course ID ="+ courseID );
        System.out.println("Course Name="+ courseName);
        System.out.println("Credit Hours="+ creditHours);
        System.out.println("Capacity="+ capacity);

    }
    
}
