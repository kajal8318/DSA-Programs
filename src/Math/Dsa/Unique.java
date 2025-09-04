package Math.Dsa;

public class Unique {
    public static void main(String[] args) {
        int[] arr={2,2,3,4,5,3,4,5,1};
        System.out.println(ans(arr));

    }
    public  static int ans(int[] arr){
        int uni=0;
        for(int  n: arr){
            uni^=n;
        }
        return uni;
    }
}
