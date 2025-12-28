package com.example.app;

import com.example.app.Employee;
import com.example.app.Student;
import com.example.app.Human;
import com.example.app.interfaces.IStudy;
import com.example.app.interfaces.IWork;

public class Main {
    public static void main(String[] args) {

        // разные типы ссылок (polymorphism)
        Human human1 = new Student("Alex", 19, "AITU");
        Student student = new Student("Maria", 20, "SDU");

        Human human2 = new Employee("John", 30, 1500);
        Employee employee = new Employee("Kate", 28, 1800);

        IStudy studyRef = new Student("Bob", 18, "KBTU");
        IWork workRef = new Employee("Anna", 35, 2200);

        // вызов методов
        human1.introduce();
        System.out.println(human1.getRole());

        student.study();
        student.showUniversity();

        employee.work();
        System.out.println("Salary: " + employee.getSalary());

        studyRef.study();
        workRef.work();
    }
}
//idk y my repo in git not showing
