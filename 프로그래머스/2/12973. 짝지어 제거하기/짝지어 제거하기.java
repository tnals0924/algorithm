import java.util.*;

class Solution
{
    //1. 같은 알파벳 2개 붙어있니? -> 둘 제거 -> 나머지 붙여
    //2. 반복 -> 같은 게 남아있니? -> 없어? -> 종료
    //스택?
    public int solution(String s)
    {
        Deque<Character> stack = new ArrayDeque<Character>();
        int size = s.length();
        
        for (int i = 0; i < size; i++) {
            char current = s.charAt(i);
            
            if (stack.peek() != null && stack.peek() == current) {
                stack.pop();
                continue;
            }
            
            stack.push(s.charAt(i));
        }
        
        return stack.isEmpty() ? 1: 0;
    }
}