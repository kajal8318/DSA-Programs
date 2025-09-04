package Math.Dsa;
import java.util.Arrays;

public class ReverseArray1 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5 ,6,7};
        System.out.println(Arrays.toString(arr));

        for(int i=0; i<arr.length/2; i++){
            int temp=arr[i];
            arr[i]= arr[arr.length-i-1];
            arr[arr.length-i-1]=temp;
        }
        System.out.println(Arrays.toString(arr));


    }
    }



