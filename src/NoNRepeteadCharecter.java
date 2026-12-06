import java.util.Scanner;

public class NoNRepeteadCharecter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        char [] st = str.toCharArray();

        for(int i=0;i<st.length;i++) {
            int count = 0;
                for(int j=0;j<st.length;j++) {
                    if (st[i] == st[j]) {
                        count++;
                    }
                }
            if(count == 1) {
                System.out.println(st[i]);
                break;
            }

        }


    }
}
