/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentmngtsystem;

/**
 *
 * @author user
 */
// addition
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Person {
    protected String id;
    protected String name;
    
//constructor
    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }
//getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Student extends Person {
    private final List<Course> enrolledCourses;
    private final Map<Course, Integer> courseScores;

    public Student(String id, String name) {
        super(id, name);
        this.enrolledCourses = new ArrayList<>();
        this.courseScores = new HashMap<>();
    }

    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            courseScores.put(course, 0); // Default: 0 (not graded)
            System.out.println(name + " enrolled in " + course.getName());
        } else {
            System.out.println(name + " is already enrolled in " + course.getName());
        }
    }

    public void assignScore(Course course, int score) {
        if (enrolledCourses.contains(course)) {
            courseScores.put(course, score);
            System.out.println("Score " + score + " assigned to " + name + " for " + course.getName());
        } else {
            System.out.println(name + " is not enrolled in " + course.getName());
        }
    }

    public void displayCourses() {//This is a public method, so it can be called from outside the class.
        System.out.println("Courses for " + name + ":"); //Prints a header with the student's name.
        for (Course course : enrolledCourses) {//Loops through each Course object in the enrolledCourses collection.
            int score = courseScores.get(course);//Retrieves the score for the current course from the courseScores map.
            Lecturer lecturer = course.getLecturer();//Retrieves the Lecturer object associated with the current course.

//Prints the course name, score, and lecturer name.
            System.out.println("- " + course.getName() + " (Score: " + (score == 0 ? "Not graded" : score)
                    + ", Lecturer: " + (lecturer != null ? lecturer.getName() : "None") + ")");
        }
    }
}

class Lecturer extends Person {
    private final List<Course> assignedCourses;

    public Lecturer(String id, String name) {
        super(id, name);
        this.assignedCourses = new ArrayList<>();
    }

    public void assignCourse(Course course) {
        if (!assignedCourses.contains(course)) {
            assignedCourses.add(course);
            course.setLecturer(this);
            System.out.println(name + " assigned to course " + course.getName());
        }
    }

    public void displayCourses() {
        System.out.println("Courses taught by " + name + ":");
        for (Course course : assignedCourses) {
            System.out.println("- " + course.getName());
        }
    }
}

class Course {
    private final String code;
    private final String name;
    private Lecturer lecturer;

    public Course(String code, String name) {
        this.code = code;
        this.name = name;
        this.lecturer = null;
    }

    public String getName() {
        return name;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }
}

class Programme {
    private final String name;
    private final List<Course> courses;

    public Programme(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println(course.getName() + " added to " + name);
        }
    }

    public boolean hasCourse(Course course) {
        return courses.contains(course);
    }

    public void displayCourses() {
        System.out.println("Courses under " + name + " programme:");
        for (Course course : courses) {
            System.out.println("- " + course.getName());
        }
    }
}

public class Studentmngtsystem {
    public static void main(String[] args) {
       // Lecturer lecturer1 = new Lecturer("L01", "Dr. Smith");
        //Lecturer lecturer2 = new Lecturer("L02", "Prof. Johnson");
        Scanner scanner = new Scanner ( System.in);
        List<Lecturer> lecturers = new ArrayList<>();
        List<Course> courses = new ArrayList<>();
        List<Student> students = new ArrayList<>();
        Programme programme = new Programme ("Computer Science");
        int numLecturers = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 1; i <= numLecturers; i++) {
            System.out.print("Enter lecturer " + i + " ID: ");
            String lecturerId = scanner.nextLine();
            System.out.print("Enter lecturer " + i + " Name: ");
            String lecturerName = scanner.nextLine();
            lecturers.add(new Lecturer(lecturerId, lecturerName));
        }

        // Adding Courses
        System.out.print("\nEnter the number of courses: ");
        int numCourses = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 1; i <= numCourses; i++) {
            System.out.print("Enter course " + i + " Code: ");
            String courseCode = scanner.nextLine();
            System.out.print("Enter course " + i + " Name: ");
            String courseName = scanner.nextLine();
            courses.add(new Course(courseCode, courseName));
            programme.addCourse(courses.get(i - 1));
        }

        // Assigning lecturers to courses
        for (Course course : courses) {
            System.out.println("\nAssign a lecturer for " + course.getName());
            for (int i = 0; i < lecturers.size(); i++) {
                System.out.println((i + 1) + ". " + lecturers.get(i).getName());
            }
            System.out.print("Choose a lecturer (enter number): ");
            int lecturerChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            Lecturer selectedLecturer = lecturers.get(lecturerChoice - 1);
            selectedLecturer.assignCourse(course);
        }

        // Adding Students
        System.out.print("\nEnter the number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 1; i <= numStudents; i++) {
            System.out.print("Enter student " + i + " ID: ");
            String studentId = scanner.nextLine();
            System.out.print("Enter student " + i + " Name: ");
            String studentName = scanner.nextLine();
            students.add(new Student(studentId, studentName));
        }

        // Enrolling students in courses
        for (Student student : students) {
            System.out.println("\nEnroll " + student.getName() + " in courses:");
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i).getName());
            }
            System.out.print("Enter the number of courses to enroll in: ");
            int numEnrollments = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            for (int j = 0; j < numEnrollments; j++) {
                System.out.print("Choose course (enter number): ");
                int courseChoice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                Course selectedCourse = courses.get(courseChoice - 1);
                student.enrollInCourse(selectedCourse);
            }
        }

        // Assigning Scores
        for (Student student : students) {
            System.out.println("\nAssign scores for " + student.getName());
            for (Course course : courses) {
                System.out.print("Enter score for " + course.getName() + ": ");
                int score = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                student.assignScore(course, score);
            }
        }

        // Display Results
        System.out.println("\n---- Lecturer Information ----");
        for (Lecturer lecturer : lecturers) {
            lecturer.displayCourses();
        }

        System.out.println("\n---- Programme Information ----");
        programme.displayCourses();

        System.out.println("\n---- Student Information ----");
        for (Student student : students) {
            student.displayCourses();
        }

        scanner.close();
    }
}
        
        /*adding lecturers
        Course course1 = new Course("CS101", "Introduction to Programming");
        Course course2 = new Course("CS102", "Data Structures");

        Programme programme1 = new Programme("Computer Science");

        Student student1 = new Student("S01", "Alice");
        Student student2 = new Student("S02", "Bob");

        lecturer1.assignCourse(course1);
        lecturer2.assignCourse(course2);

        programme1.addCourse(course1);
        programme1.addCourse(course2);

        if (programme1.hasCourse(course1)) {
            student1.enrollInCourse(course1);
        }
        if (programme1.hasCourse(course2)) {
            student2.enrollInCourse(course2);
        }

        student1.assignScore(course1, 85);
        student2.assignScore(course2, 90);

        System.out.println();
        lecturer1.displayCourses();
        lecturer2.displayCourses();

        System.out.println();
        programme1.displayCourses();

        System.out.println();
        student1.displayCourses();
        student2.displayCourses();
    }
}
*/