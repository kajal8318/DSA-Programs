package Math.Dsa;
import java.util.Arrays;
public class QuickSort {
    public static void position(int[] arr, int st, int ed){
     if(st<ed){
        int pivotInd=partition(arr, st,ed);
        position(arr,st,pivotInd-1);
        position(arr, pivotInd+1, ed);
     }
    }
    private static int partition(int[] arr, int st, int ed) {
        int i=st-1  , pivot=arr[ed];
        for(int j=st; j<ed; j++){
            if(arr[j]<pivot){
                i++;
                swap(arr,j, i);
            }
        }
        i++;
        swap(arr,ed,i);
        return i;
    }
    private static void swap(int[] arr,int i, int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={1,10, 5,2,7,4,7,8,4,7,9,3};
        position(arr, 0,arr.length-1);

            System.out.print(Arrays.toString(arr) + "  ");
    }
}
