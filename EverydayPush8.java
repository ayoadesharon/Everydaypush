//for user to keep entering number and zero to stop
import java.util.Scanner;
public class EverydayPUsh8{
public static void main(String[]args){

Scanner input = new Scanner(System.in);

int number = -1;

while (number != 0){
System.out.println("Enter number and use zero to stop");
number = input.nextInt();
}
 System.out.print(" Program has been stopped "); 
  
  }

}
