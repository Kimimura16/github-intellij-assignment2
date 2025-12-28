package com.example.app;

import com.example.app.interfaces.IStudy;
import com.example.app.interfaces.IWork;

public class Employee extends Human implements IWork, IStudy {

    private double salary;

    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void work() {
        System.out.println(name + " is working.");
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying while working.");
    }

    @Override
    public int getStudyHours() {
        return 2;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
//idk y my repo in git not showing
