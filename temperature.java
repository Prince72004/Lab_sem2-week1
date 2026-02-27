//3# Write a Java program to convert the given temperature in Fahrenheit to Celsius 
//using the following conversion formula C = F – 32 / 1.8 and display the value 
//in a tabular form.

import java.util.Scanner;
class temperature {
  public static void main(String[] args ){
 double F ,C ;
Scanner sc=new Scanner(System.in);
System.out.println("Enter temperature in Fahrenheit  ");

F=sc.nextDouble();
C=F-32/1.8;
System.out.println("    TEMPERATURE TABLE   ");
System.out.println("-------------------------------");
System.out.println( " | Fahrenheit    | Celsius    |");
System.out.printf( "%-15s %-15.2f%n", F ,C);
 }
}