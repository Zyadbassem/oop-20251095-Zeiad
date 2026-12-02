/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication205;

/**
 *
 * @author Student
 */
public class JavaApplication205 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Employee obj1 = new Manager("IT", "Zeiad", 23243.2);
        obj1.displayInfo();
        if(obj1 instanceof Manager) {
            Manager mng = (Manager) obj1;
            mng.getDepartment();
        }
        
    }
    
}
