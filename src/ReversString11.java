import java.util.Scanner;

public class ReversString11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the string");
        String str = sc.next();

        String rev = "";


        for(int i=str.length()-1; i>= 0 ; i--){

            rev = rev + str.charAt(i);
        }

        System.out.print("reveresed String is: ");
        System.out.println(rev);
    }
}
