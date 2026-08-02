import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        int truckCount = truck_weights.length;
        Deque<Integer> trucks = new ArrayDeque<>();
        Deque<int[]> bridge = new ArrayDeque<>();
        
        for (int i = 0; i < truckCount; i++) {
            trucks.offer(truck_weights[i]);
        }
        
        bridge.offer(new int[] { trucks.poll(), bridge_length });
        
        int bridgeWeight = truck_weights[0];
        int count = 1;
        
        while (!bridge.isEmpty()) {
            int[] currentBridge = bridge.peek();
            
            if (currentBridge[1] == count) {
                int[] out = bridge.poll();
                bridgeWeight -= out[0];
            }
            
            if (!trucks.isEmpty()) {
                int current = trucks.peek();
                
                if (bridgeWeight + current <= weight && bridge.size() < bridge_length) {
                    int in = trucks.poll();
                    bridge.offer(new int[] { in, count + bridge_length });
                    bridgeWeight += in;
                }
            }
            
            count++;
        }
        
        
        return count;
    }
}