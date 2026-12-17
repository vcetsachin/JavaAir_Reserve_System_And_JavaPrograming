package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;
import java.util.Scanner;

public class CountDigitUSingWhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int end = sc.nextInt();
        int count = 0;
        while (end != 0){
            end = end /10;
            count++;
        }
        System.out.println("Total Digits: "+count);
    }
}
