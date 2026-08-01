import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        Deque<Integer> queue = new ArrayDeque<>();
        int processSize = priorities.length;
        List<Integer> executed = new ArrayList<>();
        
        for (int i = 0; i < processSize; i++) {
            queue.offer(i);
        }
        
        
        while (!queue.isEmpty()) {
            System.out.println("queue: " + queue);
            int current = queue.poll();
            System.out.println("current: " + current);
            
            if (existsMaxInQueue(executed, priorities, current)) {
                queue.offer(current);
                System.out.println("isInMax");
                continue;
            }
            
            executed.add(current);
            System.out.println("execute " + executed);
        }
        
        return executed.indexOf(location) + 1; 
    }
    
    private boolean existsMaxInQueue(List<Integer> executed, int[] priorities, int current) {
        
        for (int i = 0; i < priorities.length; i++) {
            if (executed.contains(i)) {
                continue;
            }
            
            if (priorities[current] < priorities[i]) {
                return true;
            }
        }
        
        return false;
    }
}