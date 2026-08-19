/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 25029528
 */
public class Percentages {
   public static void computerPercent(double a , double b){
      
    double percent = (a/b) * 100;
   System.out.println(a + "is"+ percent+"percent of"+b);
       
   }
    public static void main(String[] args) {
       double num1 = 5.0;
       double num2 = 9.0;
       
       computerPercent(num1, num2);
       computerPercent(num2, num1);
       
    }
}
