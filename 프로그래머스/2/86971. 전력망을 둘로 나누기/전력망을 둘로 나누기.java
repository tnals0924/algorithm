import java.util.*;

class Solution {
    //모든 간선을 돌리면서 끊고 개수를 비교하면서 최솟값 갱신하기
    public int solution(int n, int[][] wires) {
        int answer = -1;
        
        for (int i = 0; i < wires.length; i++) {
            int[] current = wires[i];
            int[][] w = createWiresWithout(wires, i);
            //System.out.println("current=" + i + ", w=" + Arrays.toString(w));
            
            int a = countAllPoints(current[0], w);
            int b = countAllPoints(current[1], w);
            //System.out.println("a=" + a + ", b=" + b);
            
            int gap = Math.abs(a - b);
            
            if (answer == -1) {
                answer = gap;
            } else {
                answer = Math.min(answer, Math.abs(a - b));
            }
        }
        
        return answer;
    }
    
    private int[][] createWiresWithout(int[][] wires, int index) {
        int[][] tmp = new int[wires.length - 1][2];
        int count = 0;
        
        for (int i = 0; i < wires.length; i++) {
            if (i == index) {
                continue;
            }
            
            tmp[count][0] = wires[i][0];
            tmp[count][1] = wires[i][1];
            count++;
        }
        
        return tmp;
    }
    
    private int countAllPoints(int point, int[][] wires) {
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> queue = new ArrayDeque<>();
        
        queue.offer(point);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            if (visited.contains(current)) {
                continue;
            }
            
            visited.add(current);
            
            for (int i = 0; i < wires.length; i++) {
                if (wires[i][0] == current) {
                    queue.offer(wires[i][1]);
                } else if (wires[i][1] == current) {
                    queue.offer(wires[i][0]);
                }
            }
        }
        
        return visited.size();
    }
}