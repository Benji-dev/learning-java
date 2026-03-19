/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author Dell
 */ 

    /**
     * @param args the command line arguments
     */
public class Main {
    public static void main(String[] args) {
        // Create courses
        Course course1 = new Course("Mathematics", "MATH101");
        Course course2 = new Course("Physics", "PHYS101");
        Course course3 = new Course("Chemistry", "CHEM101");

        // Create a student and assign courses
        Student student = new Student("Alice", 20);
        student.addCourse(course1);
        student.addCourse(course2);
        student.addCourse(course3);

        // Create a lecturer and assign a course
        Lecturer lecturer = new Lecturer("Dr. Smith", 45);
        lecturer.assignCourse(course1);

        // Display student and lecturer information
        System.out.println(student);
        System.out.println(lecturer);
    }
}

