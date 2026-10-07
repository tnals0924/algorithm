import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        Map<Integer, Integer> countMap = new HashMap<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        
        for (int i = 0; i < tangerine.length; i++) {
            int current = tangerine[i];
            countMap.put(current, countMap.getOrDefault(current, 0) + 1);
        }
        
        for (Integer key : countMap.keySet()) {
            queue.offer(new int[] { key, countMap.get(key) });
        }
        
        int count = 0;
        int total = 0;
        
        while (total < k && !queue.isEmpty()) {
            total += queue.poll()[1];
            count++;
        }
        
        return count;
    }
}