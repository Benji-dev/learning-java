/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Dell
 */
public class Lecturer extends Person {
    private Course course;

    // Constructor
    public Lecturer(String name, int age) {
        super(name, age);
    }

    // Method to assign a course
    public void assignCourse(Course course) {
        this.course = course;
    }

    // Getter for course
    public Course getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return super.toString() + ", Course: " + course;
    }
}
