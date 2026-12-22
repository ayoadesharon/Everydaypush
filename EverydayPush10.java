//finding large number from user 
import java.util.Scanner;
public class EverydayPush10{
public static void main(String[]args){

Scanner input = new Scanner (System.in);

System.out.print("Enter number and use zero to stop:");
int number = input.nextInt();

int largest = number;
while( number !=0){
if (number > largest){
  largest = number;
}
System.out.print("Enter number and use zero to stop:");
  number = input.nextInt();
}
System.out.println("the largest number is : " + largest);
  }
}
