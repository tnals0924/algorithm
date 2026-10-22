import java.util.*;

class Solution {
    public String[] solution(int n, int[] arr1, int[] arr2) {
        String[] answer = new String[n];
        Arrays.fill(answer, "");
        
        for (int i = 0; i < n; i++) {
            int mask = arr1[i] | arr2[i];
            
            StringBuilder builder = new StringBuilder();
            for (int j = 0; j < n; j++) {
                int key = 1 << j;
                
                builder.append(((mask & key) == key) ? "#" : " ");
            }
            answer[i] = builder.reverse().toString();
        }
        
        return answer;
    }
}