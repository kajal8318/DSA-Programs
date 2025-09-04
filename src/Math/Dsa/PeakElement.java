package Math.Dsa;

public class PeakElement {

    public static void main(String[] args) {
        int[] n={3,4,6,8,9,2,1};
        System.out.println(SearchPeak(n));

    }
    static int SearchPeak(int[] n){
        int start=1;
        int end=n.length-2;
        while (start<=end){
            int mid=start+((end-start)/2);
            if((n[mid - 1] < n[mid]) && n[mid]> n[mid + 1]) {
                return n[mid];
            }
            else if(n[mid-1]<n[mid]){
                start=mid+1;
            }else{
                end= mid-1;
            }
        }
        return -1;

    }
}
