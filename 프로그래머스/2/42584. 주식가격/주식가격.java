import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> after = new ArrayList<>();
        
        
        for (int i = 0; i < prices.length; i++) {
            stack.addLast(prices[i]);
        }
        
        int count = 0;
        
        while (!stack.isEmpty()) {
            int current = stack.pollLast();
            
            answer[count] = count;
            
            if (!after.isEmpty()) {
                for (int i = count - 1; i >= 0; i--) {
                    int loopAfter = after.get(i);
                    
                    if (current > loopAfter) {
                        answer[count] = count - i;
                        break;
                    }
                }
            }
            
            after.add(current);
            count++;
        }
        
        return reverse(answer);
    }
    
    private int[] reverse(int[] array) {
        int arraySize = array.length;
        int[] tmp = new int[arraySize];
        
        for (int i = 0; i < arraySize; i++) {
            tmp[i] = array[arraySize - i - 1];
        }
        
        return tmp;
    }
}