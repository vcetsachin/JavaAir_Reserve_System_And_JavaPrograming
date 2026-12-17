package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

import java.util.Scanner;

public class ConsonatCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter alphabet: ");
        char alphabet = sc.next().charAt(0);
        if(alphabet=='a' || alphabet=='e' || alphabet=='i' || alphabet=='o' ||  alphabet=='e'){
            System.out.print(alphabet+" is vowels");
        }
        else{
            System.out.println(alphabet+" is not consonant");
        }
    }
}
