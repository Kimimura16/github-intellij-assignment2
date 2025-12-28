package com.example.app;

import com.example.app.interfaces.IStudy;

public final class Student extends Human implements IStudy {

    public final String university; // final field

    public Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying at " + university);
    }

    @Override
    public int getStudyHours() {
        return 6;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public final void showUniversity() { // final method
        System.out.println("University: " + university);
    }
}
//idk y my repo in git not showing