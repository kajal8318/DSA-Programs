package Math.Dsa;

import java.util.Arrays;
import java.util.Vector;

public class PairSum1 {
    public static int[] pairSum(int[] arr,int target){
        int st=0;
        int end=arr.length-1;
        while( st<end){
            if(arr[st]+arr[end]<target){
                st++;
        }else if(arr[st]+arr[end]>target){
            end--;
        }else{
            return new int[]{st,end};
        }
    }
        return new int[]{};
}

    public static void main(String[] args) {
       int[] arr={2,4,5,6,8} ;
       int target=11;
      int[] ans =pairSum(arr,target);
        System.out.println(Arrays.toString(ans));


       }
    }
