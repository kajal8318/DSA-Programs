package Math.Dsa;

public class FindLast {
    public static void main(String[] args) {
        int[] arr = {4, 6, 3,};
        int target = 3;

        System.out.println(findLast(arr, target, arr.length - 1));
    }
        static int findLast(int[] arr, int target, int index){
            if(index==-1){
                return -1;
            }
            if(arr[index]==target){
                return index;
            }
            return findLast(arr, target,index-1);
        }


    }
