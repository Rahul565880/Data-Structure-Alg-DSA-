

import java.util.Scanner;

public class PracticeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        String str = sc.next();
//        String rev = "";
//        for(int i=str.length()-1; i>= 0 ; i--){
//            rev = rev + str.charAt(i);
//        }
//
//        System.out.println(rev);


        // reverse a number

        int num  = sc.nextInt();
         int rev =0;
         int original = num;
         boolean ispalindrome = false;

        while (num > 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
       // System.out.println(rev);

        //Palindrome Number
        if(rev == original) {
           ispalindrome = true;
        } else {
            ispalindrome = false;
        }
        System.out.println(ispalindrome);

    }

}
