package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.Arrays;

public class RemoveDuplicatesElements {
    public static void main(String[] args){

        int[] arr = {1,2,3,1,2,5,6,7,8,5,9,10,7};
        int[] temp = new int[arr.length];
        int count = 0;

        for(int i=0; i<arr.length; i++){
            boolean duplicates = false;

            for (int j=0; j<count; j++){
                if (arr[i] == temp[j]){
                    duplicates = true;
                    break;
                }
            }
            if (!duplicates){
                temp[count] = arr[i];
                count++;
            }
        }
        int[] result = Arrays.copyOf(temp, count);
        System.out.println(Arrays.toString(result));

    }
}
