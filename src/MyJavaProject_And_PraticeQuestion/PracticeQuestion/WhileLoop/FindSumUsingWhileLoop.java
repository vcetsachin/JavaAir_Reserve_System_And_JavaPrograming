package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.Scanner;

public class FindSumUsingWhileLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the last number: ");
        int end = sc.nextInt();
        int sum = 0;
        int i=0;
        while (i<= end){
            sum = sum+i;
            i++;
        }
        System.out.println("The sum is "+sum);

    }

}
