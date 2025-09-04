package Math.Dsa;
import java.util.*;

public class TwoSortedArray {


    public static Vector<Integer> mergeTwoArray(int[] arr1, int[] arr2, int n1, int n2){
        Vector<Integer> vec=new Vector<>();
        int i=0,   j=0 ;
        while(i<n1 && j<n2) {
            if (arr1[i] < arr2[j]) {
                vec.add(arr1[i]);
                i++;
            } else {
                vec.add(arr2[j]);
                j++;
            }
        }
        while(i<n1){
            vec.add(arr1[i]);
            i++;
        }
        while(j<n2){
            vec.add(arr2[j]);
            j++;
        }
        return vec;
    }


    public static void main(String[] args) {
        int[] arr1={1,3,5,6};
        int[] arr2={2,4,7,8};
        Vector<Integer> vec=  mergeTwoArray(arr1,arr2,arr1.length,arr2.length);
        System.out.println(vec);



    }
}
