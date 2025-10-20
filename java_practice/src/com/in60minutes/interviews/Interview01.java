package com.in60minutes.interviews;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee{
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee() {
    }

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
public class Interview01 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
              new Employee(102,"Raju","HR",25471.00),
                new Employee(182,"Harsha","IT",83251.00),
                new Employee(121,"Sekhar","ECE",69762.00),
                new Employee(194,"Kiran","IT",48241.00),
                new Employee(42,"Jhon","HR",23218.00)
        );
        Map<String,Double> output = employees.stream().collect(Collectors
                .groupingBy(Employee::getDepartment
                        ,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(output);
    }
}
