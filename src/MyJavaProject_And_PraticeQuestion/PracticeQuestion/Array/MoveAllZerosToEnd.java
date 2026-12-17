package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.Arrays;

public class MoveAllZerosToEnd {
    public static  void main(String[] args){

        System.out.println("Moves All Zeros To End");
        //2,3,0,3,0,4,5,0,9,8,0;
        int[] arr= {2,3,0,3,0,4,5,0,9,8,0};
        int j=0;
        for (int i=0; i<arr.length; i++){
            if (arr[i]!=0){
                arr[j]=arr[i];
                j++;
            }
        }
        while(j<arr.length){
            arr[j] = 0;
            j++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
