import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        PriorityQueue<int[]> maxPq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        PriorityQueue<int[]> minPq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        Set<Integer> deleted = new HashSet<>();
        
        for (int i = 0; i < operations.length; i++) {
            String current = operations[i];
            if (current.contains("I")) {
                int num = Integer.parseInt(current.split(" ")[1]);
                //System.out.println("insert=" + num);
                
                maxPq.offer(new int[] { num, i });
                minPq.offer(new int[] { num, i });
            } else if ("D 1".equals(current)) {
                while (!maxPq.isEmpty() && deleted.contains(maxPq.peek()[1])) {
                    int[] poll = maxPq.poll();
                    //System.out.println("lazy delete=" + Arrays.toString(poll));
                }
                
                
                if (maxPq.isEmpty()) {
                    continue;
                }
                
                int[] max = maxPq.poll();
                //System.out.println("delete max=" + max[0]);
                
                if (!deleted.contains(max[1])) {
                    deleted.add(max[1]);
                }
            } else {
                while (!minPq.isEmpty() && deleted.contains(minPq.peek()[1])) {
                    int[] poll = minPq.poll();
                    //System.out.println("lazy delete=" + Arrays.toString(poll));
                }
                
                if (minPq.isEmpty()) {
                    continue;
                }
                
                int[] min = minPq.poll();
                //System.out.println("delete min=" + min[0]);
                
                if (!deleted.contains(min[1])) {
                    deleted.add(min[1]);
                }
            }
        }
        
        while (!maxPq.isEmpty() && deleted.contains(maxPq.peek()[1])) {
            int[] poll = maxPq.poll();
            //System.out.println("lazy delete=" + Arrays.toString(poll));
        }
        
        while (!minPq.isEmpty() && deleted.contains(minPq.peek()[1])) {
            int[] poll = minPq.poll();
            //System.out.println("lazy delete=" + Arrays.toString(poll));
        }
        
        if (!maxPq.isEmpty() && !minPq.isEmpty()) {
            return new int[] { maxPq.poll()[0], minPq.poll()[0] };
        }
        
        return new int[] { 0, 0 };
    }
}