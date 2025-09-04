package Math.Dsa;

import java.util.*;

class Solution {
    public static int solution(int n, int[] arr) {
        Arrays.sort(arr); // sort the array
        int median = arr[n / 2]; // get the median
        int cost = 0;

        for (int num : arr) {
            cost += Math.abs(num - median); // add the cost to make each element equal to median
        }

        return cost;
    }

    public static void main(String[] args) {
        int[] arr={2,4,6,8,10,14};
        System.out.println(solution(6, arr));
    }
}
