package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class ConditonalStatement {
    public static void main(String args[]){
        Scanner sc = new  Scanner(System.in);
//        System.out.println("Enter the marks");
//        int marks = sc.nextInt();
//
//        if(marks>=90){
//            System.out.println("Grade A");
//        }
//       else if(marks>=80){
//            System.out.println("Grade A");
//        }
//        else if(marks>=70){
//            System.out.println("Grade A");
//        }
//        else if(marks>=60){
//            System.out.println("Grade A");
//        }
//        else{
//            System.out.println("Fail");
//        }

        System.out.println("Enter the age ");
        int age = sc.nextInt();
        System.out.println("Marks ");
        int hsc = sc.nextInt();

        System.out.println("Enter the CET marks");
        int cet = sc.nextInt();

        if(age>=18){
            if(hsc>=80){
                if(cet>=60){
                    System.out.println("Your are eligible for admission.");
                }
                else{
                    System.out.println("Your are not eligible for admission due to hsc marks.");
                }
            }
            System.out.println("You are not eligible for admission due to hsc marks.");
        }
        System.out.println("You are not eligible for admission due your age.");


    }
}
