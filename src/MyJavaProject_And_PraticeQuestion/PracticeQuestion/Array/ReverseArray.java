package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.Arrays;

public class ReverseArray {

    public static int[] reverseArray(int[] arr, int start, int end){

        while (start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        return arr;
    }
    public static void main(String[] args){
        int arr[] = {2,3,4,5,6,7,8,9,10,11};
        int start = 0;
        int end = arr.length-1;
      int[] result = reverseArray(arr,start, end);
      System.out.print(Arrays.toString(result));
    }
}
