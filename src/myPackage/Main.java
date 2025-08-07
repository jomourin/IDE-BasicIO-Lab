/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package myPackage;

import java.util.Scanner;

/**
 *
 * @author jom
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
       
        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        int currentYear = 2025;
        int yearAtSixty = currentYear + (60- age);
        
        System.out.println("Hello " + name + ", you are " + age + " years old!");
        System.out.println("You will turn 60 years old in the year " + yearAtSixty + ".");
    }
    
}
