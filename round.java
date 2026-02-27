//You are required to write a program that performs various operations on a double variable num. The operations include finding the round, ceil, floor values, and casting to an integer.

import java.util.Scanner;
import java.lang.Math;

class round {
   public static void main(String[] args){
Scanner sc =new Scanner(System.in);
System.out.println("Enter the Number ");
double num= sc.nextDouble();



System.out.println("Roundoff value : " + Math.round(num));
System.out.println("Ceil value : " + Math.ceil(num));
System.out.println("Floor value : " + Math.floor(num));
System.out.println("Integer value : " + (int) (num));



}


}
