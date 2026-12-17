package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;
import java.util.*;
public class FindTheInterSectionOfTwoArray {
    public static void main(String[] args){
        System.out.println("Find the intersection of two array");
        int[] arr1 = {3,5,6,2,7,8,2};
        int[] arr2 = {1,2,3,4,5,3,3,5,5,7};

        Set<Integer> seen = new HashSet<>();
        Set<Integer> interSection = new HashSet<>();

        for (int num : arr1){
              seen.add(num);
        }
        for (int num : arr2){
            if (seen.contains(num)){
                interSection.add(num);
            }
        }
        for (int num : interSection){
            System.out.print(num+" ");
        }
    }

}
