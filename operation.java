import java.util.Scanner;
class operation{
  
 public static void main(String[] args ){
   
 Scanner sc=new Scanner(System.in);

System.out.println("Enter the First number :");
 int num1=sc.nextInt();


System.out.println("Enter the Second number :");
 int num2=sc.nextInt();


int max= (num1 > num2)? num1 : num2;
int min = (num1 > num2)? num2 : num1;

 System.out.println(" SUM = "+ (num1+num2) ); 

 System.out.println(" Difference = "+ (num1-num2) ); 


 System.out.println(" Multiply = "+ (num1*num2) ); 


 System.out.println(" Quotient = "+ ((double) num1/ (double) num2) ); 

 System.out.println("Maximum Number : "+max);

 System.out.println("Minimum Number : "+min);

 }

}