package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.Scanner;

public class FindTheSmallestDigitUsingWhileLoop {
    public static void main(String[] args){
        System.out.println("Find Smallest number");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int large = 10;
        while(num != 0){
            int digit = num % 10;
            if (large>digit){
                large = digit;
            }
            num = num / 10;
        }
        System.out.println("Smallest digit in given number: "+large);
    }
}
