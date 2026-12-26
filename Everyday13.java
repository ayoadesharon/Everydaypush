//Geometry calculator
import java.util.Scanner;
public class Everyday13{
public static void main(String[]args){
  
 Scanner input = new Scanner(System.in);

System.out.println( "___Geometry calculator___");
System.out.println(" press 1 to calculate Area of a circle");
System.out.println(" press 2 to calculate Area of a Rectangle");
System.out.println(" press 3 to calculate Area of a Triangle");

 System.out.print("Enter your choice : ");
 int choice = input.nextInt();
 
 switch (choice){
  case 1:
  System.out.println( " Area of a circle ");
 
  System.out.print( "Enter radius: ");
  double radius = input.nextDouble();
  
  double pie = 3.5;
  double result= pie * radius;
  System.out.println("Area of a circle is :" + result);
  break;
 
  case 2 :
  System.out.println(" Area of rectangle ");
 
  System.out.print( "Enter length: ");
  double length = input.nextDouble();
 
  System.out.print( "Enter width: ");
  double width = input.nextDouble();
  
  double answer = length * width;
  
  System.out.println("Area of a rectangle is :" + answer );
  break;
 
  case 3:
  System.out.println( " Area of Triangle ");
  
  System.out.print( "Enter base: ");
  double base = input.nextDouble();
 
  System.out.print( "Enter height: ");
  double height = input.nextDouble();
  
  double solution =  0.5 * (base * height);
  System.out.println("Area of a triangle is :" + solution);
  break;
  default :
  System.out.print("Invalid");
  break;
 }
  
  }
}
