package com.example;
public class Employee {
    private int id;
    private String name;
    private int age;
    private String department;
    private double salary;
    private int experience;

    public Employee(int id, String name, int age, String department, double salary, int experience) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.experience = experience;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public int getExperience() { return experience; }

    public String toString() {
        return id + " " + name + " " + age + " " + department + " " + salary + " " + experience;
    }
}