import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        Stack<Integer> stack = new Stack<Integer>();
        
        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            if (!stack.isEmpty()) {
                int peek = stack.peek();
                if (peek == current) {
                    stack.pop();
                }
            }
            
            stack.push(current);
        }
        int stackSize = stack.size();
        int[] answer = new int[stackSize];
        
        for (int i = stackSize - 1; i >= 0; i--) {
            answer[i] = stack.pop();
        }
        
        return answer;
    }
}