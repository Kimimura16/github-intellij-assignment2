package com.example.app;

public class Employee extends Human {

    private String company;
    private float salary;

    public static String species = "Homo Sapiens";

    public Employee(int age, String name, boolean isAlive,
                    String company, float salary) {
        super(age, name, isAlive);
        this.company = company;
        this.salary = salary;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
