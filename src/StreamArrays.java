import java.util.Arrays;

public class StreamArrays {
    public static void main(String[] args) {
        int arr [] = {12, 23,4,4,3,2,5,5};

        int sum1= Arrays.stream(arr).sum();
        System.out.println(sum1);

       int max1 =  Arrays.stream(arr).max().getAsInt();

       Arrays.stream(arr)
               .sorted();

        System.out.println(Arrays.toString(arr));
    }
}
