import java.util.Scanner;

public class ReverseUsingStringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter the String to reverse");
        String str = sc.next();

        StringBuilder s1 = new StringBuilder(str).reverse();

        System.out.println(s1);
    }
}
