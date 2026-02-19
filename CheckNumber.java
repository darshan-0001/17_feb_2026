import java.util.Scanner;

public class CheckNumber {
    public static void main (String[]args) {
        Scanner abc = new Scanner(System.in);
        System.out.println("enter the number you want to check");
        int x = abc.nextInt();
        if(x>0){
                 if(x%2==0){
                    System.out.println("the given number is even");
                 }
                 else{
                    System.out.println("the given number is odd");
                 }
        }   
     else   if(x==0){
            System.out.println("the given number is zero");

        }
        else {
            System.out.println("the given number is negative");
        }
    }
}