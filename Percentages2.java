/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author 25029528
 */
import java.util.Scanner;
public class Percentages2 {
    public static void computerPercent(double a , double b){
        
         double percent = (a/b) * 100;
   System.out.println(a + "is"+ percent+"percent of"+b);
        
    }

    public static void main(String[] args) {
        
     Scanner input = new Scanner(System.in);
   
    System.out.println("Enter first num");
    double num1 = input.nextDouble();
     
    System.out.println("Enter second num");
    double num2 = input.nextDouble();
    
    computerPercent(num1, num2);
    computerPercent(num2, num1);
    }
}
