public class Course {

    int courseId;
    String courseName;
    int duration;

    public Course(int courseId, String courseName, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
    }

    public void displayCourse() {
        System.out.println("---------------------------");
        System.out.println("Course ID : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Duration : " + duration + " Months");
    }
}