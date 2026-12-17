package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

public class ForLoop {
    public static void main(String[] args){
        System.out.println("Odd Number");
        int number = 0;
        int sum =0;
        int sum1 =0;

        for(int i=number; i<=10003; i++){
            if(i%2==0){
                sum = sum+i;
            }
            else{
                sum1= sum1+i;            }
        }
        System.out.println(sum);
        System.out.println(sum1);
        int finalSum = sum-sum1;
        if(sum>sum1){
            finalSum = sum-sum1;
        }
        else{
            finalSum = sum1-sum;
        }
        System.out.println(finalSum);
    }

}
