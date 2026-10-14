import java.util.*;

//최단경로 구하는 문제 -> 전부 경로 경우의 수 전부 1로 놓고 업데이트 (bottom-up)
//or DP/DFS
class Solution {
    public int solution(int m, int n, int[][] puddles) {
        int[][] dp = new int[m+1][n+1];
        
        //집 경로 1로 초기화
        dp[1][1] = 1;
        
        //물 웅덩이인 곳 마킹
        for (int[] puddle : puddles) {
            dp[puddle[0]][puddle[1]] = -1;
        }
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (dp[i][j] == -1 || (i == 1 && j == 1)) {
                    continue;
                }
                
                //물 웅덩이인 경우에는 아예 경로 초기화시켜버리기 (이 문제에서 제일 중요함)
                int down = dp[i-1][j] == -1 ? 0 : dp[i-1][j];
                int right = dp[i][j-1] == -1 ? 0 : dp[i][j-1];
                
                //dp가 무엇인지 정하기 (제일 중요함)
                dp[i][j] = (down + right) % 1_000_000_007;
                //System.out.println(Arrays.deepToString(dp));
            }
        }
        
        
        return dp[m][n];
    }
}