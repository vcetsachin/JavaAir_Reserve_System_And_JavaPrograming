package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class FindLargestElement {

    public static int findLargeNumber(int[] arr, int smallNum, int start){

        while(start< arr.length-1){
            if (smallNum<arr[start]){
                smallNum = arr[start];
            }
            start++;
        }
        return smallNum;
    }
    public static void main(String[] args){

        int arr[] = {7,6,45,4,9,6,55,4,90,2};
        int start = 0;
        int smallNum = 0;
        int result = findLargeNumber(arr,start,smallNum);
        System.out.println("Result: "+result);

    }

}
