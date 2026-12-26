/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

import java.util.ArrayList;

/**
 *
 * @author ACER
 */
public class Registration {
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
public void AvailableCourse(){
    if (Courses.isEmpty())
        System.out.println("No courses available");
    for(Course course1 : Courses)
        course1.courseInfo();
}
}
