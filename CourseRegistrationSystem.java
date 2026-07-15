import java.util.ArrayList;
import java.util.Scanner;

public class CourseRegistrationSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== COURSE REGISTRATION SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Register Student for Course");
            System.out.println("4. View Students");
            System.out.println("5. View Courses");
            System.out.println("6. View Registered Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    addCourse();
                    break;

                case 3:
                    registerCourse();
                    break;

                case 4:
                    viewStudents();
                    break;

                case 5:
                    viewCourses();
                    break;

                case 6:
                    viewRegisteredStudents();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        students.add(new Student(id, name));

        System.out.println("Student Added Successfully!");
    }

    // Add Course
    static void addCourse() {

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Duration (Months): ");
        int duration = sc.nextInt();

        courses.add(new Course(id, name, duration));

        System.out.println("Course Added Successfully!");
    }

    // Register Student
    static void registerCourse() {

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        Student foundStudent = null;
        Course foundCourse = null;

        for (Student s : students) {
            if (s.studentId == studentId) {
                foundStudent = s;
                break;
            }
        }

        for (Course c : courses) {
            if (c.courseId == courseId) {
                foundCourse = c;
                break;
            }
        }

        if (foundStudent != null && foundCourse != null) {

            foundStudent.registeredCourse = foundCourse.courseName;

            System.out.println("Course Registered Successfully!");

        } else {

            System.out.println("Student ID or Course ID Not Found!");

        }

    }

    // View Students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }

    }

    // View Courses
    static void viewCourses() {

        if (courses.isEmpty()) {
            System.out.println("No Courses Found!");
            return;
        }

        for (Course c : courses) {
            c.displayCourse();
        }

    }

    // View Registered Students
    static void viewRegisteredStudents() {

        boolean found = false;

        for (Student s : students) {

            if (!s.registeredCourse.equals("Not Registered")) {
                s.displayStudent();
                found = true;
            }

        }

        if (!found) {
            System.out.println("No Student Has Registered For Any course!");
        }

    }

}