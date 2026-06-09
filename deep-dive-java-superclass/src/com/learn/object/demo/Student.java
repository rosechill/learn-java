package com.learn.object.demo;

public class Student implements Cloneable {

    private String name;
    private Course course;

    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    //Shadow Clone
//    @Override
//    public Object clone() throws CloneNotSupportedException {
//        return super.clone();
//    }
    //Deep Clone
    @Override
    public Object clone() throws CloneNotSupportedException {
        Student clonedStudent = (Student) super.clone();
        clonedStudent.course = (Course) course.clone();
        return super.clone();
    }

}
