package Math.Dsa;

import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr={0,1,3,5,2,4};
        cyclic(arr);
        System.out.println(Arrays.toString(arr));

    }
    public static void cyclic(int[] arr){
        int i=0;
        while(i< arr.length){
            int corect=arr[i];
            if(arr[i]!=arr[corect]){
                swap(arr,i,corect);
            }else{
                i++;
            }
        }
    }
    public static void swap(int [] arr, int first, int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }


}
