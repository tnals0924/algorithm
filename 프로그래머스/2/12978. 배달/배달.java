import java.util.*;

//1. 마을 양방향(양방향 그래프) -> 간선 복사 도로 연결 (자기가 속한 마을도 포함)
//2. N개의 마을 중에서 K 시간 이하로 배달 가능한 마을에서 주문
//3. graph = [ 1번: [[node, cost], [node, cost]], 2번: [[node, cost], [node, cost]]]
class Solution {
    public int solution(int N, int[][] road, int K) {
        List<int[]>[] graph = new ArrayList[N + 1];
        
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }
        
        //양방향 그래프로 놓기
        for (int[] r : road) {
            graph[r[0]].add(new int[] { r[1], r[2] });
            graph[r[1]].add(new int[] { r[0], r[2] });
        }
        
        int[] dist = new int[N + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        //최단 거리 뽑기 (노드, cost)
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        
        dist[1] = 0;
        pq.offer(new int[] { 1, 0 });
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            //이 cost는 시작부터 지금까지의 거리를 저장해둔 건데, 이게 예전에 저장해둔 거는 업데이트가 안되어있을 수도 있음
            int cost = current[1];
            
            if (cost > dist[node]) continue;
            
            //node랑 연결된 모든 간선을 확인하기
            for (int[] next : graph[node]) {
                int nextNode = next[0];
                int nextCost = cost + next[1];
                
                //MAX_VALUE로 초기화했기 때문에 맨 처음 nextNode의 거리에 대한 비교를 할 때도 
                //nextCost가 무조건 작게 나와 성공함.
                if (nextCost < dist[nextNode]) {
                    dist[nextNode] = nextCost;
                    pq.offer(new int[] { nextNode, nextCost });
                }
            }
        }
        
        int answer = 0;
        
        for (int i = 0; i < dist.length; i++) {
            if (dist[i] <= K) {
                answer++;
            }
        }
        
        return answer;
    }
}