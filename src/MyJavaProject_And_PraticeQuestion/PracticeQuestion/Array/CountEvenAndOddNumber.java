package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Array;

public class CountEvenAndOddNumber {

    public static void CountEvenAndOdd(int[] arr, int EvenCount,int OddCount, int start){
        while(start<arr.length){
            if (arr[start]%2==0){
               EvenCount++;
            }
            else {
              OddCount++;
            }
            start++;
        }
        System.out.println("Total Even Count Number: "+EvenCount);
        System.out.println("Total Odd Count Number: "+OddCount);
    }
    public static void main(String[] args){
        System.out.println("Count Event and odd number");
        int arr[] = {1,2,3,4,5,6,7,8,9,10,12,13,14,15,18,19,22};
        int Evencount = 0;
        int Oddcount = 0;
        int start = 0;
        CountEvenAndOdd(arr, Evencount, Oddcount, start);




    }
}
