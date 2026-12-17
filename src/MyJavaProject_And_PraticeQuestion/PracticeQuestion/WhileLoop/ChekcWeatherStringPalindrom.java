package MyJavaProject_And_PraticeQuestion.PracticeQuestion.WhileLoop;

public class ChekcWeatherStringPalindrom {
    public static void main(String[] args){

        System.out.println("Check Palindrome or not");
        //Example "nayan"
        boolean palindrome = true;
        String name = "Nayann";
        String capital = name.toLowerCase();
        int j= capital.length()-1;
        for (int i=0; i<capital.length(); i++){
                if(capital.charAt(i)==capital.charAt(j)){
                    palindrome = true;
                }
                else {
                    palindrome = false;
                    break;
                }
                j--;
        }
        if(palindrome==true){
            System.out.println("The word it id the palindrome");
        }
        else {
            System.out.println("The word it is not the palindrome");
        }
    }
}
