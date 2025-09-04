package Math.Dsa;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;

public class ArraySearch {
    public static void main(String[] args) {
        int[] arr={2,4,5,6,7,4,8};
        int target=4;
      ArrayList<Integer> ans=findElem(arr,4,0,new ArrayList<>());
        System.out.println(ans);

    }

//    static void findElem(int[] arr, int target, int index){
//     if(index==arr.length){
//         return ;
//     }
//     if(arr[index]==target){
//          list.add(index);
//     }
//     findElem(arr,target,index+1);
//
//    }
static ArrayList<Integer> findElem(int[] arr, int target, int index,ArrayList<Integer> list){
    if(index==arr.length){
        return list;
    }
    if(arr[index]==target){
        list.add(index);
    }
    return findElem(arr,target,index+1,list);

}
}
