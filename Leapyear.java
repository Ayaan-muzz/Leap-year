import java.util.Scanner;
public class Leapyear {
  public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    int Number = scn.nextInt();
    if (Number%4==0) {
        System.out.println("Leap Year");
    }  else {
        System.out.println("Not Leap year");   
    } 
}
} 