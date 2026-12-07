import java.util.Arrays;
import java.util.Scanner;

public class StringAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();

        if(s1.length() != s2.length()){
            System.out.println("the given string is not anagram");
        }

        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();


        Arrays.sort(ch1);
        Arrays.sort(ch2);

        if(Arrays.equals(ch1, ch2)){
            System.out.println("the given String is anagram");
        } else {
            System.out.println("the given string is not anagram");
        }
    }
}
