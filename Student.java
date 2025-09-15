package com.mycompany.csc229_211review_lab02hw;

/**
 * Student class represents a student and extends Person
 */
public class Student extends Person {

    private double gpa;
    private String address;

    // Constructor
    public Student(String name, short age) {
        super(name, age);
    }

    // Getter and setter for GPA
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Implement abstract methods from Person
    @Override
    public String getAddress() {
        return address;
    }
    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    // toString method for printing
    @Override
    public String toString() {
        return "Student Name: " + getName() +
                ", Age: " + getAge() +
                ", Address: " + getAddress() +
                ", GPA: " + gpa;
    }
}
