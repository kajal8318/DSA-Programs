package Math.Dsa;

public class MaximumSum {
    public static void main(String[] args) {

        int[] arr={1,2,3,4,5};
        int maxSum= Integer.MIN_VALUE;
        int currSum=0;
        for(int num: arr){
            currSum+=num;
                maxSum= Math.max(currSum, maxSum);
                if(currSum<0){
                    currSum=0;


            }

        }
        System.out.println(maxSum);

    }
}
