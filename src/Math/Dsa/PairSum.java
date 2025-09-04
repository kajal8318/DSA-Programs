package Math.Dsa;
import java.util.*;

public class PairSum {
    public static void main(String[] args) {
        int[] arr={4,2,7,1,9};
        int target=10;
       Vector<Integer> ans= returnPair(arr,target);
        System.out.println(ans);

    }
    public static Vector<Integer> returnPair(int[] arr, int target){
        Vector<Integer> ans=new Vector<>();
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    ans.add(i);
                    ans.add(j);
                    return ans;

                }
            }
        }
        return ans;

    }
}
