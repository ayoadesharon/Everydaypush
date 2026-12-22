//password checker
import java.util.Scanner;
public class EverydayPush8{
public static void main(String[]args){

Scanner input = new Scanner (System.in);

int password = 5050;
int guess = 0 ;
while ( guess != password){
System.out.println("Enter pin");
guess = input.nextInt();
}
  System.out.print("Unlocked");
  }
}
