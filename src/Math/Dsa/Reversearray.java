package Math.Dsa;

import java.util.Arrays;

public class Reversearray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        System.out.println(arr);
        reverseArray(arr);
        System.out.print(Arrays.toString(arr)+ " ");


    }
    public  static void reverseArray(int[] arr){
        int st=0; int end=arr.length-1;
        while(st<end){
            swap(arr,st, end);
            st++;
            end--;
        }

    }

    private static void swap(int[] arr,int st, int end) {
        int temp=arr[st];
        arr[st]=arr[end];
        arr[end]=temp;
    }
}
