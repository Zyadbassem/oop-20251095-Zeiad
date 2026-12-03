package com.mycompany.mavenproject49;
import java.util.Scanner;

class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public Rectangle() {
        length = 0;
        width = 0;
    }
    public double calculateArea() {
        return length * width;
    }
    public boolean isSquare() {
        return length == width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
    
}
public class Mavenproject49 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
         System.out.print("Enter length: ");
        double l = in.nextDouble();
        System.out.print("Enter width: ");
        double w = in.nextDouble();
        Rectangle r = new Rectangle(l,w);
        System.out.println("Length : " + r.getLength());
        System.out.println("Width : " + r.getWidth());
        System.out.println("Area : " + r.calculateArea());
        
        if(r.isSquare()){
            System.out.println("Square");
        }
            else {
                    System.out.println("Not Square");
                    }
        }
        
    }
