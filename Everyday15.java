// checking if a an integer is postive ,negative , or zero
import java.util.Scanner;
public class EveryDay15{
public static void main(String[]args){

Scanner input = new Scanner(System.in);
System.out.print("Enter number :");
int number =input.nextInt();

if ( number > 0){
System.out.print( number +":number is Postive");
}
else if ( number < 0){
System.out.print(number + ":number is negative");
}
 else{
 System.out.print( number + ": number is Zero");
 } 
  
  }
}
