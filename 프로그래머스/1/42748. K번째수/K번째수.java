import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        
        for (int index = 0; index < commands.length; index++) {
            int i = commands[index][0];
            int j = commands[index][1];
            int k = commands[index][2];
            int[] tmp = new int[j - i + 1];

            int tmpCount = 0;
            for (int arrayIndex = i - 1; arrayIndex < j; arrayIndex++) {
                tmp[tmpCount] = array[arrayIndex];
                tmpCount++;
            }
            
            Arrays.sort(tmp);
            
            answer[index] = tmp[k - 1];
        }
        
        return answer;
    }
    
}