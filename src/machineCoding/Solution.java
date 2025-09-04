package machineCoding;

import java.util.*;

class Solution {
    public static int solution(int n, int[] arr) {
        if (n == 0) return 0;

        int up = 1, down = 1;

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                up = down + 1;
            } else if (arr[i] < arr[i - 1]) {
                down = up + 1;
            }
        }

        return Math.max(up, down);
    }

    public static void main(String[] args) {
        int[] arr={1,4,2,8,6,9,7,11};
        System.out.println(solution( 8, arr));
//        for(int a: arr){
//            System.out.println(a);
//        }
    }
}
