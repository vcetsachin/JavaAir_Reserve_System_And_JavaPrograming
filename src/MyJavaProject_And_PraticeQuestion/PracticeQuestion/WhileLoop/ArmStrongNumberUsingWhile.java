package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

import java.util.Scanner;

public class ArmStrongNumberUsingWhile {
    public static void main(String[] args){
        System.out.print("ArmStrong Number: ");
        Scanner sc = new Scanner(System.in);
        int num  = sc.nextInt();
        int temp = num;
        int sum = 0;

        while (num != 0){
            int digit = num % 10;
            sum = sum + digit * digit * digit;
            num = num / 10;
        }
        if (temp == sum){
            System.out.println("ArmStrong Number");
        }
        else {
            System.out.println("Not ArmStrong Number");
        }
    }
}
