

import java.util.Arrays;
import java.util.HashSet;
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
//
//        int num  = sc.nextInt();
//         int rev =0;
//         int original = num;
//         boolean ispalindrome = false;
//
//        while (num > 0) {
//            int digit = num % 10;
//            rev = rev * 10 + digit;
//            num = num / 10;
//        }
       // System.out.println(rev);

        //Palindrome Number
//        if(rev == original) {
//           ispalindrome = true;
//        } else {
//            ispalindrome = false;
//        }
//        System.out.println(ispalindrome);
//



        // find the largest element in array practice

        int n = sc.nextInt();

        int arr[] = new int[n];


        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
//        int max = arr[0];
//        for(int i=1;i<arr.length;i++) {
//            if( arr[i] > max){
//                 max = arr[i];
//            }
//        }
//
//
//        System.out.println(max);
//
//
//

        // second largest element in array


//        Arrays.sort(arr);
//        System.out.println(arr[arr.length - 2]);


        // revers an array
//        int start = 0;
//        int end  = arr.length-1;
//       while (start < end){
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//
//        }
//        System.out.println(Arrays.toString(arr));


        //Remove the duplicate
//          HashSet<Integer> hs = new HashSet<>();
//        for(int num : arr) {
//            hs.add(num);
//        }
//        System.out.println(hs);
//




        // Two sum



//        int target = sc.nextInt();
//
//        for(int i=0;i<arr.length;i++) {
//            for(int j=i+1;j<arr.length;j++){
//
//                if(arr[i] + arr[j] == target) {
//                    System.out.println("Numbers: " + arr[i] + " and " + arr[j]);
//
//                    System.out.println("Indices: "   + i + " and " + j);
//                }
//            }
//        }


        //  move Zeros to end

            int j=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i] != 0){
                arr[j] = arr[i];
                j++;
            }
        }
        while (j<arr.length) {
            arr[j] = 0;
            j++;
        }
        System.out.println(Arrays.toString(arr));

    }

}
