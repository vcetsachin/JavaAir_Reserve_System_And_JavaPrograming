package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array.Demo2DArray;

public class FindMissingNumberZeroToOne {
    public static void main(String[] args){
        int arr[] = {0,1,2,3,5};
        int sum = 0;
        int n = arr.length;
        for(int i=0; i<arr.length; i++){
             sum = sum+arr[i];
        }
        int actualSum =(n*(n+1))/2;
        int missing = actualSum - sum;
        System.out.println("Missign Number is: "+missing);
    }
}
