package Math.Dsa;
import java.util.Arrays;

public class ReverseArray2 {
    public static void main(String[] args) {


        String[] arr = {" a", "b", "c", "d"};
        StringBuilder r = new StringBuilder();
        for (int i = arr.length; i > 0; i--) {
            r.append(arr[i-1]).append(" ");
        }
        String[] ra=r.toString().split(" ");
        System.out.println(Arrays.toString(ra));

    }
}
