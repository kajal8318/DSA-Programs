package Math.Dsa;

public class DupicateNum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,1,2,3};
        int result=duplicateNum(arr);
        System.out.println(result);
    }

    public static int duplicateNum(int[ ] arr){
        int result=0;
        for(int num: arr){
            result^=num;

        }
        return result;
    }
}
