import java.util.*;

class Solution {
    private int answer = 0;
    
    public int solution(int k, int[][] dungeons) {
        boolean[] visited = new boolean[dungeons.length];
        
        dfs(k, dungeons, answer, visited);
        
        return answer;
    }
    
    public void dfs(int k, int[][] dungeons, int count, boolean[] visited) {
        answer = Math.max(count, answer);
        
        for (int i = 0; i < dungeons.length; i++) {
            if (visited[i]) {
                continue;
            }
            
            int[] current = dungeons[i];
            int min = current[0];
            int cost = current[1];
            
            if (k < min) {
                continue;
            }
            
            visited[i] = true;
            dfs(k - cost, dungeons, count + 1, visited);
            visited[i] = false;
        }
    }
}