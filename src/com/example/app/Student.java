package com.example.app;

public class Student extends Human {

    private String university;
    private float gpa;

    public Student(int age, String name, boolean isAlive,
                   String university, float gpa) {
        super(age, name, isAlive);
        this.university = university;
        this.gpa = gpa;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    // Overridden method
    @Override
    public String getRole() {
        return "Student";
    }
}