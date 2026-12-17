package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Functon;

public class IsEvenOrNot {

    public static boolean isEven(int num, boolean flag){
        if (num%2==0){
            flag = true;
        }
        else {
            flag = false;
        }
        return flag;
    }
    public  static void main(String[] args){
         int num =11;
         boolean flag = true;
     boolean result = isEven(num, flag);
     System.out.println("Even or not: "+result);
    }
}
