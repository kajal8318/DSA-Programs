import java.util.Arrays;

public class Arrayss {

    public static void reverse(int[] arr, int start, int end){
        if(start>=end) return;
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            reverse(arr, start+1, end-1);
        }

    }

    public static void main(String[] args) {
        int[]  arr={1,2,3,4,5,6,7};
        System.out.println(Arrays.toString(arr));
        for(int i=0; i<=arr.length-1; i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
        reverse(arr,0, arr.length-1);
        for(int num: arr){
            System.out.print(num+ " ");
        }

    }
}
