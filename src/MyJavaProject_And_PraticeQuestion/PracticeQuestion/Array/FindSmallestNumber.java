package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class FindSmallestNumber {
    public static int smallestNumber(int[] arr, int largest, int start){
        while(start<arr.length){
            if (largest>arr[start]){
                largest = arr[start];
            }
            start++;
        }
        return largest;
    }
    public static void main(String[] args){
        int arr[] = {7,9,4,-2,0,4,1,6,7,45};
        int largest = Integer.MAX_VALUE;
        int start = 0;
       int result = smallestNumber(arr, largest,start);
       System.out.println("The smallest element in given array is: "+result);
    }
}
