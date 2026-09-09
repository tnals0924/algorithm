import java.util.*;

class Solution {
    
    public String solution(String number, int k) {
        Deque<Character> stack = new ArrayDeque<>();
        int deleted = 0;
        
        for (int i = 0; i < number.length(); i++) {
            char current = number.charAt(i);
            
            while (!stack.isEmpty() && stack.peek() < current && deleted < k) {
                stack.pop();
                deleted++;
            }
            
            stack.push(current);
        }
        
        while (deleted < k) {
            stack.pop();
            deleted++;
        }
        
        StringBuilder sb = new StringBuilder();
        
        while (!stack.isEmpty()) {
            sb.append(stack.pollLast());
        }
        
        return sb.toString();
    }
}