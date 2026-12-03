package com.mycompany.mavenproject50;
import java.util.Scanner;
class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }
    public Employee() {
        employeeName = "";
        employeeID = 0;
        salary = 0;
    }
    public void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }
    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
    
}
public class Mavenproject50 {

    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = in.nextInt();
        Employee[] emp = new Employee[n];
        
        for (int i = 0; i < n; i++) {
            in.nextLine();
            System.out.println("Employee " + (i + 1));
            System.out.print("Enter name: ");
            String name = in.nextLine();
            System.out.print("Enter ID: ");
            int id = in.nextInt();
            System.out.print("Enter salary: ");
            double salary = in.nextDouble();
            emp[i] = new Employee(name, id, salary);
        }
         if (n > 0) {
            emp[0].increaseSalary(10);
        }
         for (int i = 0; i < n; i++) {

            System.out.println("Name: " + emp[i].getEmployeeName());
            System.out.println("ID: " + emp[i].getEmployeeID());
            System.out.println("Salary: " + emp[i].getSalary());

            if (emp[i].isHighSalary()) {
                System.out.println("High Salary");
            } else {
                System.out.println("Not a High Salary");
            }
        }
    }
}
