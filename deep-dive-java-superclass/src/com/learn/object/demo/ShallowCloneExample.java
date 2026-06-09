package com.learn.object.demo;

public class ShallowCloneExample {

    public static void main(String[] args) throws CloneNotSupportedException {
        Course course = new Course();
        course.setCourseName("Math");

        Student orginalStudent = new Student("Alice", course);
        Student clonedStudent = (Student) orginalStudent.clone();

        System.out.println(orginalStudent == clonedStudent);
        System.out.println(orginalStudent.getCourse() == clonedStudent.getCourse());

    }
}
