public class Course {
private String courseID, courseName;
private int creditHours;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public Course(String cousreID, String courseName, int creditHours){
    this.courseID= courseID;
    this.courseName= courseName;
    this.creditHours= creditHours;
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
    public void courseInfo(){
        System.out.println("Course ID ="+ courseID );
        System.out.println("Course Name="+ courseName);
        System.out.println("Credit Hours="+ creditHours);
    }
    
}
