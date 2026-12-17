package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.Scanner;

public class CalculateFactorialNumerUsingWhile {
    public static void main(String[] args){
        System.out.println("Find the factorial number.");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int factorial = 1;

        if (num==0){
            factorial=1;
        }
        int i=1;
        while(i<=num){
            factorial = factorial*i;
            i++;
        }

        System.out.println("The factorial number of the "+num+" is "+factorial+".");

        sc.close();
    }
}
