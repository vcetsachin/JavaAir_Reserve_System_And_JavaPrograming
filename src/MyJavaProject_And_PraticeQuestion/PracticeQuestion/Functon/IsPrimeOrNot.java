package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Functon;

import java.util.Scanner;

public class IsPrimeOrNot {

    public static void main(String[] args){

         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the number: ");
         int num = sc.nextInt();
         boolean flag = true;

        if (num <= 1) {     //1,3,5,7,11
            flag = false;
        }
        int i=2;
        while(i*i<=num){
            if (num%2==0){
                flag = false;
                break;
            }
            i++;
        }
        if (flag==true){
            System.out.println("The number is the prime number.");
        }
        else{
            System.out.println("The number is the not a  prime number");
        }
    }
}
