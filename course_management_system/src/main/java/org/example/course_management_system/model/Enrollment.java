package org.example.course_management_system.model;

public class Enrollment {

    private long id;
    private String studentName;
    private long courseId;

    public Enrollment() {
    }

    public Enrollment(long id, String studentName, long courseId) {
        this.id = id;
        this.studentName = studentName;
        this.courseId = courseId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public long getCourseId() {
        return courseId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }
}