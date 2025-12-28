package com.example.app;

public abstract class Human {

    protected String name;
    protected int age;

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // абстрактный метод
    public abstract String getRole();

    public void introduce() {
        System.out.println("My name is " + name + ", I am " + age + " years old.");
    }
}
//idk y my repo in git not showing