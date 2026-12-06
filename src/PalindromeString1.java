import java.util.Scanner;

public class PalindromeString1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String st = sc.next();
        int left  = 0;
        int right = st.length()-1;
        boolean isPalindrome = true;

        while (left < right) {
            if(st.charAt(left) != st.charAt(right)){
               isPalindrome = false;
            }

            left ++;
            right--;
        }
        if(isPalindrome) {
            System.out.println("the given String is palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }
}
