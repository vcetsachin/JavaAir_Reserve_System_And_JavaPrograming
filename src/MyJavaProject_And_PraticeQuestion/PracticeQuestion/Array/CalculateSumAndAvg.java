package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class CalculateSumAndAvg {
    public static int findAvgSum(int[] arr, int sum, int avg){
        int start = 0;
        while(start<arr.length){
            sum+=arr[start];
            start++;
        }
        avg = sum/arr.length;
        System.out.println("Sum of the element: "+sum);
        return avg;
    }

    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int sum = 0;
        int avg = 0;
        int result =  findAvgSum(arr, sum, avg);
        System.out.println("Average of the element: "+result);


    }
}
