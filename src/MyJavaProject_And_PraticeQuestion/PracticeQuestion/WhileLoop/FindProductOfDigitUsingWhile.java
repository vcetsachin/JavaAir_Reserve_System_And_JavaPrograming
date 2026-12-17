package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.Scanner;

public class FindProductOfDigitUsingWhile {
    public static void main(String[] args){
        System.out.println("Product of digits: ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int product = 1;
        while(num!=0){
              int digit = num % 10;
              if (digit !=0){
                  product = digit * product;
              }
              num   = num / 10;
        }
        System.out.println("Product of the digit: "+product);
    }
}
