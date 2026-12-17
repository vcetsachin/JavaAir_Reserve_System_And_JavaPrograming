package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class FindSecondLargestElement {
    public static int findSecondLargestElement(int[] arr, int largest, int secondLarge, int start){
        while (start<arr.length){
            if (largest<arr[start]){
                secondLarge = largest;
                largest = arr[start];
            }
            else if (secondLarge< arr[start] && arr[start]!=largest){
                secondLarge = arr[start];
            }

            start++;
        }

        return secondLarge;
    }
    public static void main(String[] args){
        int[] arr = {-1,-2,-3,-4,-5};
        int start= 0;
        int largest = Integer.MIN_VALUE;
        int secondLargest = arr[0];
        int result = findSecondLargestElement(arr, largest, secondLargest, start);
        System.out.println("Second Large: "+result);
    }
}
