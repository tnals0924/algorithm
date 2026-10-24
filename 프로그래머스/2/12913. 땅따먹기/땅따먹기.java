import java.util.*;

class Solution {
    //1 -> 2, 3, 4
    int solution(int[][] land) {
        int n = land.length;
        int[][] dp = new int[n][4];
        
        for (int i = 0; i < 4; i++) {
            dp[0][i] = land[0][i];
        }
        
        for (int i = 0; i < land.length; i++) {
            if (i == 0) continue;
            
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    if (k == j) continue;
                    
                    dp[i][j] = Math.max(dp[i][j], land[i][j] + dp[i-1][k]);
                }
            }
        }
        
        //System.out.println(Arrays.deepToString(dp));
        
        int max = dp[n-1][0];
        
        for (int i = 0; i < 4; i++) {
            if (dp[n-1][i] > max) {
                max = dp[n-1][i];
            }
        }

        return max;
    }
}