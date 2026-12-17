package MyJavaProject_And_PraticeQuestion.PracticeQuestion;

public class NeastedForDemo {
    public static void main(String[] args) {


//        *
//       **
//      ***
//     ****
//    *****

//        for (int i =1; i <= 9; i++) {
//            for (int j =8; j >= i; j--) {
//                System.out.print(" ");
//            }
//            for(int k=1; k<=i; k++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }


//                            ********
//                             *******
//                              ******
//                               *****
//                                ****
//                                 ***
//                                  **
//                                   *

//        for(int i=1; i<=10; i++){
//            for(int j=2; j<=i; j++){
//                System.out.print(" ");
//            }
//            for(int k=10; k>=i; k--){
//                System.out.print("*");
//            }
//            System.out.println();
//        }


//           *
//          * *
//         * * *
//        * * * *
//       * * * * *
//      * * * * * *

//        for(int i=1; i<=8; i++){
//            for(int j=8; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k=1; k<=i; k++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


//               1
//              2 2
//             3 3 3
//            4 4 4 4
//           5 5 5 5 5
//          6 6 6 6 6 6
//         7 7 7 7 7 7 7
//        8 8 8 8 8 8 8 8


//        for(int i=1; i<=8; i++){
//            for(int j=8; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k=1; k<=i; k++){
//                System.out.print(i+" ");
//            }
//            System.out.println();
//        }


//     1
//     0 1
//     1 0 1
//     0 1 0 1

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=i; j++){
//               if ((i+j)%2==0){
//                   System.out.print("0 ");
//               }
//               else{
//                   System.out.print("1 ");
//               }
//            }
//
//            System.out.println();
//           }



//                 ********
//                  ********
//                   ********
//                    ********
//                     ********

//        for (int i=1; i<=5; i++){
//            for(int j=1; j<i; j++){
//                System.out.print(" ");
//            }
//            for(int k=0; k<5 ; k++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


//         *
//        * *
//       * * *
//      * * * *
//     * * * * *
//      * * * *
//       * * *
//        * *
//         *

//        for (int i=1; i<=10; i++){
//            for (int j=10; j>=i; j--){
//                System.out.print(" ");
//            }
//            for (int k=1; k<=i; k++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//
//        for (int i=1; i<=10; i++){
//            for (int j=0; j<=i; j++){
//                System.out.print(" ");
//            }
//            for(int k=9; k>=i; k--){
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }


//
//      +         +
//      + +     + +
//      + + + + + +
//      + +     + +
//      +         +

        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
















    }
}