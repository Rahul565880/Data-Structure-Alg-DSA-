import java.util.HashSet;

public class RmvDuplicate {
    public static void main(String[] args) {
        int [] arr = {1,2,4,5,3,1,0};

        HashSet<Integer> hs = new HashSet<>();
        boolean res= false;
        for(int i=0;i<arr.length;i++) {
            if(!hs.add(arr[i])){
                res = true;
                 break;
            }
        }
        System.out.println("Contains duplicate: " + res );
    }
}
