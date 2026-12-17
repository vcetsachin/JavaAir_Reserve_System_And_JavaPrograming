package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division");
        System.out.println("Enter the two numbers:");
        int a =  sc.nextInt();
        int b =  sc.nextInt();
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice){
            case 1: System.out.println("Addition: "+(a+b));
               break;
            case 2: System.out.println("Subtrraction: "+(a-b));
                break;
            case 3: System.out.println("Multipication is: "+(a*b));
                break;
            case 4: System.out.println("Division is: "+(a/b));
                break;
            default: System.out.println("Invalid choice");
                break;

        }
    }
}
