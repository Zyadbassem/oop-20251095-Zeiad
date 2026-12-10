/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication209;

class Student {
    private int studentId;
    private String studentName;
    private static int studentCount = 0;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        studentCount += 1;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public static int getStudentCount() {
        return studentCount;
    }
    
    public void displayInfo() {
        System.out.println("Studnet name: " + studentName + " id: " + studentId);
    }
    
    
    
}
public class JavaApplication209 {
    public static void main(String[] args) {
       Student obj1 = new Student(12, "Zeiad");
       Student obj2 = new Student(132, "Eiad");
       Student obj3 = new Student(162, "Nour");
       Student obj4 = new Student(152, "Heba");
       
        obj1.displayInfo();
        obj2.displayInfo();
        obj3.displayInfo();
        obj4.displayInfo();
        
        System.out.println(Student.getStudentCount());

    }
    
}
