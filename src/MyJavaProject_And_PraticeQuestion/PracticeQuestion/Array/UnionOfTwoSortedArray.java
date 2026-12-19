//package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;
//
//import java.util.*;
//public class UnionOfTwoSortedArray {
//    public static void main(String[] args){
//        int[] arr1 = {3, 5, 10, 10, 10, 15, 15, 20};
//        int[] arr2 = {5, 10, 10, 15, 30};
//
//        Set<Integer> set = new TreeSet<>();
//
//        for (int num : arr1){
//            set.add(num);
//        }
//        for (int num : arr2){
//            set.add(num);
//        }
//        System.out.println(set);
//    }
//}

package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;
import java.util.*;
public class UnionOfTwoSortedArray {

    public static List<Integer> findUnion(int[] arr1, int[] arr2) {
        List<Integer> union = new ArrayList<>();
        int i = 0, j = 0;
        int n = arr1.length, m = arr2.length;

        while (i < n && j < m) {
            // Skip duplicate elements in arr1
            if (i > 0 && arr1[i] == arr1[i - 1]) {
                i++;
                continue;
            }
            // Skip duplicate elements in arr2
            if (j > 0 && arr2[j] == arr2[j - 1]) {
                j++;
                continue;
            }

            // Compare elements and add the smaller one
            if (arr1[i] < arr2[j]) {
                union.add(arr1[i]);
                i++;
            } else if (arr1[i] > arr2[j]) {
                union.add(arr2[j]);
                j++;
            } else {
                // Both are equal: add once and move both pointers
                union.add(arr1[i]);
                i++;
                j++;
            }
        }

        // Add remaining elements from arr1
        while (i < n) {
            if (i == 0 || arr1[i] != arr1[i - 1]) {
                union.add(arr1[i]);
            }
            i++;
        }

        // Add remaining elements from arr2
        while (j < m) {
            if (j == 0 || arr2[j] != arr2[j - 1]) {
                union.add(arr2[j]);
            }
            j++;
        }

        return union;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 5, 10, 10, 10, 15, 15, 20};
        int[] arr2 = {5, 10, 10, 15, 30};

        System.out.println(findUnion(arr1, arr2)); // Output: [3, 5, 10, 15, 20, 30]
    }
}

