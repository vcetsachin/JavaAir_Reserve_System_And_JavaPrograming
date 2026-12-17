package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class OddNumber {

    public static void working(int a, int b){
        System.out.println("The table of the number "+a);
        for(int i=a; i<=b; i++){
            if (i%2!=0){
                System.out.println(i);
            }
        }

    }


    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter start number1: ");
        int a = sc.nextInt();
        System.out.print("Enter end number2: ");
        int b = sc.nextInt();
        working(a, b);
    }

}
