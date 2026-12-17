package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class Demo {

    public static void working(int a){
        System.out.println("The table of the number "+a);
        for(int i=1; i<=a*10; i++){
            if (i%a==0){
                System.out.println(i);
            }
        }

    }


    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the number whos get table: ");
        int a = sc.nextInt();
        working(a);
    }

}
