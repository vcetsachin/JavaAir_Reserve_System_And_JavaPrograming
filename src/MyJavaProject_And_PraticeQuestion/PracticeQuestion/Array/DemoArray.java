package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.Scanner;

public class DemoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array from keyboard");
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int larg = 0;

        for(int i=0; i<5; i++){
            if (arr[i]>larg){
                larg = arr[i];
            }
        }
      System.out.println("Largest number in the given array: "+larg);
    }
}
