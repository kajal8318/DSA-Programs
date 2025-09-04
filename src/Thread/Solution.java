package Thread;
import java.util.*;

class Solution {

    public static List<Integer> findDisappearedNumbers(int[] arr) {
        int i=0;
        while(i< arr.length){
            int correct=arr[i]-1;
            if(arr[i]<=arr.length && arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }else{
                i++;
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int index=0; index<arr.length; index++ ){
            if(arr[index]!=index+1){
                list.add(index+1);
            }
        }
        return list;
    }
    public static void swap(int [] arr, int first, int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    public static void main(String[] args) {
        int[] arr= {2,1,4,6,2,7,7,1};
        List<Integer> list=findDisappearedNumbers(arr);
        System.out.println(list);
    }
}