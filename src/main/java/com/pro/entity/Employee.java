package com.pro.entity;

import javax.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empId;

    private String name;
    private int age;
    private double salary;
    private String city;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    // 🔥 Hibernate requires default constructor
    public Employee() {}

    // Constructor without department
    public Employee(String name, int age, double salary, String city) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.city = city;
    }

    // Constructor with department
    public Employee(String name, int age, double salary, String city, Department department) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.city = city;
        this.department = department;
    }

    // ---------------- Getters & Setters ----------------

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return empId + " | " + name + " | " + age + " | " + salary + " | " + city +
                " | Dept: " + (department != null ? department.getDeptName() : "No Department");
    }
}
