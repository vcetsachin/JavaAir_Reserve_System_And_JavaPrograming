package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.Arrays;
import java.util.Scanner;

public class SearchElementUsuinfLenarSearch {

    public static boolean SearchElement(int[] arr, int target, boolean flag){
        for (int i=0; i<arr.length; i++){
            if(target==arr[i]){
                flag = true;
                break;
            }
            else{
                flag = false;
            }
        }
        return flag;
    }
    public static void main(String[] args){
        System.out.println("Search element using search element");
        boolean flag = true;
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(Arrays.toString(arr));
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the target element: ");
        int target = sc.nextInt();
      boolean result =  SearchElement(arr, target, flag);
        System.out.println(result);

    }
}
