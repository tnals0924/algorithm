class Solution {
    public long solution(int n) {
        if (n <= 2) {
            return n;
        }
        
        int[] dp = new int[n];
        dp[0] = 1;
        dp[1] = 2;
        
        for (int i = 3; i <= n; i++) {
            dp[i - 1] = (dp[i - 2] + dp[i - 3]) % 1234567;
        }
        
        return dp[n - 1];
    }
}