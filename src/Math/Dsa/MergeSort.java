package Math.Dsa;

import java.util.Vector;

public class MergeSort {
    public static void mergeSort(int[] arr,int st, int ed){
     if(st>=ed) {
         return ;
     }
         int mid = st + (ed - st) / 2;
         mergeSort(arr, st, mid);
         mergeSort(arr, mid + 1, ed);
        merge(arr, st, mid, ed);
    }

    private static void merge(int[] arr, int st, int mid, int ed) {
        Vector<Integer> temp = new Vector<>();
        int i=st, j=mid+1;
        while(i<=mid&& j<=ed){
            if(arr[i]<arr[j]){
                temp.add(arr[i]);
                i++;
            }else{
                temp.add(arr[j]);
                j++;
            }
        }
        while(i<=mid){
            temp.add(arr[i]);
            i++;
        }
        while(j<=ed){
            temp.add(arr[j]);
            j++;
        }
        for (int k = 0; k < temp.size(); k++) {
            arr[st + k] = temp.get(k);
        }
    }

    public static void main(String[] args) {
        int[] arr={4,6,2,8,7,9};
        mergeSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }

    }

}
