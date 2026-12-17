package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class DivisibleBy5Or11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        if(number%5==0 && number%11==0){
                System.out.println(number+" is a divisible by 5 and 11");
            }
            else{
                System.out.println(number+" is not a divisible by 5 and 11");
            }
        }
}
