package com.example.app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Human human = new Human(40, "Alex", true);
        human.introduce();
        System.out.println("Role: " + human.getRole());

        System.out.print("Enter employee name: ");
        String empName = scanner.nextLine();

        System.out.print("Enter employee age: ");
        int empAge = scanner.nextInt();

        System.out.print("Enter salary: ");
        float salary = scanner.nextFloat();
        scanner.nextLine(); // clear buffer

        System.out.print("Enter company: ");
        String company = scanner.nextLine();

        Employee employee = new Employee(empAge, empName, true, company, salary);

        employee.setSalary(employee.getSalary() + 500);
        employee.introduce();
        System.out.println("Role: " + employee.getRole());
        System.out.println("Company: " + employee.getCompany());
        System.out.println("Salary: " + employee.getSalary());
        System.out.println("Species: " + Employee.species);

        Student student = new Student(19, "Maria", true, "MIT", 3.8f);
        student.introduce();
        System.out.println("Role: " + student.getRole());
        System.out.println("University: " + student.getUniversity());
        System.out.println("GPA: " + student.getGpa());

        scanner.close();
    }
}