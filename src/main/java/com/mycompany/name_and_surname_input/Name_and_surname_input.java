/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.name_and_surname_input;
import java.util.Scanner;
/**
 *
 * @author Ri_leigh
 */
public class Name_and_surname_input {

    public static void main(String[] args) {
     
        Scanner scan = new Scanner(System.in);
        
        System.out.println("-----Accept User Details-----");
        
        System.out.print("> Enter First Name: ");
        String fName = scan.nextLine();
        
        System.out.print("\n >  Enter Last Name: ");
        String lName = scan.nextLine();
        
         System.out.print("\n > What's Your Age: ");
         int age = scan.nextInt();
         
         System.out.println("\n--- Display User Details---");
         
         System.out.println("Hi " + fName + " " + lName + ", you are..." + age + " years old. \n DZAMMNNNN!!! YOU OLDDDDD :( ");
         
         
    }
        
        
}
