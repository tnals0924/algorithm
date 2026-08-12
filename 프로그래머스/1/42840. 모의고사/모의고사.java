import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        int[][] patterns = { {1, 2, 3, 4, 5}, {2, 1, 2, 3, 2, 4, 2, 5}, {3, 3, 1, 1, 2, 2, 4, 4, 5, 5} };
        int[] correctCount = new int[3];
        
        for (int i = 0; i < answers.length; i++) {
            for (int j = 0; j < 3; j++) {
                int[] currentPattern = patterns[j];
                
                if (answers[i] == currentPattern[i % currentPattern.length]) {
                    correctCount[j]++;
                }
            }
        }
        
        int max = 0;
        List<Integer> answer = new ArrayList<>();
        
        for (int i = 0; i < correctCount.length; i++) {
            if (correctCount[i] > max) {
                max = correctCount[i];
            }
        }
        
        for (int i = 0; i < correctCount.length; i++) {
            if (correctCount[i] == max) {
                answer.add(i + 1);
            }
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}