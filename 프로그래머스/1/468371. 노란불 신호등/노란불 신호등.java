import java.util.*;

class Solution {
    public int solution(int[][] signals) {
        //전체 카운트 구해서 곱하기
        int totalSum = 1;
        for (int i = 0; i < signals.length; i++) {
            totalSum *= (signals[i][0] + signals[i][1] + signals[i][2]);
        }
        
        Map<Integer, Integer> countMap = new HashMap<>();
        Map<Integer, Integer> indexMap = new HashMap<>();
        int count = 0;
        
        while (count <= totalSum) {
            int yellowCount = 0;
            int signalLength = signals.length;
            
            for (int i = 0; i < signalLength; i++) {
                int currentIndex = indexMap.getOrDefault(i, 0);
                int currentCount = countMap.getOrDefault(i , 0);
                
                if (signals[i][currentIndex] == (currentCount + 1)) {
                    indexMap.put(i, (currentIndex + 1) % 3);
                    countMap.put(i, 0);
                } else {
                    countMap.put(i, currentCount + 1);
                }
                
                if (currentIndex == 1) {
                    yellowCount++;
                }
            }
            
            count++;
            
            if (yellowCount == signalLength) {
                return count;
            }
        }
        
        return -1;
    }
}