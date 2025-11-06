package PartA_DI;

public class Course {
    private String courseName;
    private String courseCode;

    public Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    public String getCourseDetails() {
        return courseName + " (" + courseCode + ")";
    }
}
