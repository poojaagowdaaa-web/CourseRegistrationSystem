public class Student {

    int studentId;
    String studentName;
    String registeredCourse;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.registeredCourse = "Not Registered";
    }

    public void displayStudent() {
        System.out.println("---------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Course : " + registeredCourse);
    }
}