package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class FindSecondSmallestElement {
    public static int secondSmallests(int[] arr, int smallest, int secondSmallest, int start){
        while(start<arr.length){
            if (smallest>arr[start]){
                secondSmallest = smallest;
                smallest = arr[start];
            }
            else if(secondSmallest>arr[start] && smallest!=arr[start] ){
                secondSmallest = arr[start];
            }
            start++;
        }
        return secondSmallest;
    }

    public static void main(String[] args){
        int arr[] = {0,1,2,3,4,5,6,7,8,9,10,-1};
        int smallest = Integer.MAX_VALUE;
        int secondSmallest=0;
        int start = 0;
        int result = secondSmallests(arr,smallest, secondSmallest, start);
        System.out.println("Second largest element in given array: "+result);

    }
}
