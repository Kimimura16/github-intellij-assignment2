package com.example.app;

public class Human {

    private int age;
    private String name;
    private boolean isAlive;

    public Human(int age, String name, boolean isAlive) {
        this.age = age;
        this.name = name;
        this.isAlive = isAlive;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public void introduce() {
        System.out.println("Hello, my name is " + name);
    }

    public String getRole() {
        return "Human";
    }
}
