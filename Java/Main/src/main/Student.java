/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Dell
 */
import java.util.ArrayList;

public class Student extends Person {
    private final ArrayList<Course> course;

    // Constructor
    public Student(String name, int age) {
        super(name, age);
        course = new ArrayList<>();
    }

    // Method to add a course
    public void addCourse(Course course) {
        if (course.size() < 3) {
            course.add(course);
        } else {
            System.out.println("Student can't have more than 3 courses.");
        }
    }

    // Getter for courses
    public ArrayList<Course> getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return super.toString() + ", Courses: " + course;
    }
}
