//Develop a module that demonstrates the usage of various methods from the Math class in Java. The program should showcase at least five different methods (e.g., Math.abs, Math.sqrt, Math.pow, Math.sin, Math.cos).


import java.util.Scanner;
import java.lang.Math;

class math { 
 
public static void main(String[] args ){
 Scanner sc =new Scanner(System.in);
 System.out.println("Enter the value : " );
double num=sc.nextDouble();

System.out.println("Abstract value  : " + Math.abs(num));

System.out.println("Square root  value  : " + Math.sqrt(num));

System.out.println("Power value  : " + Math.pow(num , 2));

System.out.println("Sin value  : " + Math.sin(num));

System.out.println("Cos value  : " + Math.cos(num));

 }
}
