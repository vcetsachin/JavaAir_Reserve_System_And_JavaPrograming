package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

import java.util.*;

public class FindDuplicatesElements {
    public static void main(String[] args){
        System.out.println("Find Duplicates Elements");
        int[] arr = {9,2,2,3,4,5,6,7,1,8,2,9,2,1,4};
        Set<Integer> Check = new HashSet<>();
        Set<Integer> Duplicates = new HashSet<>();

        for(int num : arr){
            if (!Check.add(num)){
                Duplicates.add(num);
            }
        }
        for (int Dup : Duplicates){
            System.out.print(Dup+" ");
        }
    }
}