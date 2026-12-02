package javaapplication205;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Student
 */
public class Manager extends Employee{
    private String department;

    public Manager(String department, String name, double salary) {
        super(name, salary);
        this.department = department;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + super.name + " Salary: " + super.salary + " Department: " + department);
        
    }

    public String getDepartment() {
        return department;
    }
    
}
