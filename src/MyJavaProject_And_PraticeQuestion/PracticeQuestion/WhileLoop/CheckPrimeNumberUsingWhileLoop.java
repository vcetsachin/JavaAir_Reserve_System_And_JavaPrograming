package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.*;
public class CheckPrimeNumberUsingWhileLoop {
    public static void main(String[] args) {
        System.out.println("Check weather number is the prime or not");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        boolean flags = true;

        if (num<=1){
            flags = false;
        }
        int i=2;
        while(i*i<=num){
            if (num%i==0){
                flags = false;
                break;
            }
            i++;
        }
        if (flags==true){
            System.out.println(num+" is a prime number.");
        }
        else{
            System.out.println(num+" is does not a prime number.");
        }
        sc.close();
    }
}
