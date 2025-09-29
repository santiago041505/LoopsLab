/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaloop;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class LoopsLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hello! Choose a Problem");
        System.out.println("Problem (Multiplication Table Generator):   1");
        System.out.println("Problem (Sum of Natural Numbers):           2");
        System.out.println("Problem (Factorial Calculator):             3");
        System.out.println("Problem (Even and Odd Numbers):             4");
        System.out.println("Problem (Reverse Digits of a Number):       5");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Problem 1: Multiplication Table");
                System.out.println("Enter a positive integer:");
                int A = input.nextInt();
                for (int a = 1; a <= 10; a++) {
                    System.out.println((A * a));
                }
                break;
            case 2:
                System.out.println("Problem 2: Sum of Natural Numbers");
                System.out.println("Enter a Number");
                int B = input.nextInt();
                int sum = 0;
                int b = 1;
                while (b <= B) {
                    sum += b;
                    b++;
                }
                System.out.println("Sum:"+sum);
                break;
            case 3:

                System.out.println("Problem 3: Factorial Calculator");
                System.out.println("Enter an Integer");
                int C = input.nextInt();
                int c = 1;
                int fact = 1;
                do {
                    fact *= c;
                    c++;
                } while (c <= C);
                System.out.println("Factorial is:"+fact);
                break;
            case 4:
                System.out.println("Even and Odd Numbers");
                System.out.println("Enter a Number");
                int D = input.nextInt();
                for (int d=1; d<=D; d++) {
                   if (d%2==0){
                       System.out.println("Even:"+d);
                   }
                }
                for (int e=1; e<=D;e++){
                    if (e%2!=0){
                        System.out.println("Odd:"+e);
                    }
                    
                }
                break;
            case 5:
                System.out.println("Reverse Digits of a Number");
                System.out.println("Enter a Number");
                int F = input.nextInt();
                
                while (F>0){
                    System.out.println(F);
                    F--;
                }
                break;
                
        }

    }

}
