public class Resursion4 {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int target=10;

        System.out.println(binarySearch(arr,target,0,arr.length-1));

    }
    public static int binarySearch(int[] arr, int target, int start, int end){
        if(end<start){
            return -1;
        }
        int mid= start+((end-start)/2);
        if(arr[mid]==target){
            return arr[mid];
        }
        if(target>arr[mid]){
            return binarySearch(arr, target, mid+1,end);
        }
            return binarySearch(arr, target, start, mid-1);

    }
}
