import java.util.*;

class Solution {
    public int solution(int[][] triangle) {
        int x = triangle.length;
        int y = triangle[x-1].length;
        //System.out.println("x=" + x + ", y=" + y);
        int[][] dp = new int[x][y];
        
        dp[0][0] = triangle[0][0];
        
        for (int i = 0; i < x; i++) {
            if (i == x - 1) {
                break;
            }
            
            for (int j = 0; j < i + 1; j++) {
                if (j == x) {
                    continue;
                }
                dp[i+1][j] = Math.max(dp[i+1][j], dp[i][j] + triangle[i+1][j]);
                dp[i+1][j+1] = Math.max(dp[i+1][j+1], dp[i][j] + triangle[i+1][j+1]);
            }
        }
        
        // for (int i = 0; i < dp.length; i++) {
        //     System.out.println("dp=" + Arrays.deepToString(dp));
        // }
        
        int[] last = dp[x-1];
        int max = last[0];
        
        for (int i = 0; i < last.length; i++) {
            if (max <= last[i]) {
                max = last[i];
            }
        }
        
        
        return max;
    }
}