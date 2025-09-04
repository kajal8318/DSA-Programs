package Tree;

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // sender_size
        int[] sender = new int[n];
        for (int i = 0; i < n; i++) {
            sender[i] = sc.nextInt();
        }

        int m = sc.nextInt(); // receiver_size
        int[] receiver = new int[m];
        for (int i = 0; i < m; i++) {
            receiver[i] = sc.nextInt();
        }

        // Use DP to find LCS
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (sender[i - 1] == receiver[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        System.out.println(dp[n][m]);
    }
}
