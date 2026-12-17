package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;
import java.util.Scanner;

public class FindLargestNumberUsingWhileLoop {
    public static void main(String[] args){
        System.out.println("Largest Digit in given number");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        //4565493244568 = 9;
        int large = 0;
        while (num != 0){
            int digit = num % 10;
            if(digit>large){
                large = digit;
            }
            num = num / 10;
        }
        System.out.println("Large number: "+ large);
    }
}
