import java.util.*;

class Solution {
    //n: 지점 개수, s: 출발 지점, fares: 간선 [(노드1, 노드2, cost)]
    //최저 택시 요금 -> 겹치는 곳(A, B) 같이 타고 가는 구간 + 따로 타고가는 구간
    //같이 타는 구간과 따로 타고 가는 구간을 나눠야 하나? -> 나누는 기준이 뭔데?
    //같이 타고 가는 경우, 따로 타고 가는 경우도 있음
    //와... A와 B와 S로 구간을 나누서 최소를 계속 갱신해 나간다......
    public int solution(int n, int s, int a, int b, int[][] fares) {
        List<int[]>[] graph = new ArrayList[n + 1];
        
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        //반대방향 간선 등록
        for (int[] f : fares) {
            graph[f[0]].add(new int[] { f[1], f[2] });
            graph[f[1]].add(new int[] { f[0], f[2] });
        }
        
        int[] distA = calculateMinDists(n, a, graph);
        int[] distB = calculateMinDists(n, b, graph);
        int[] distS = calculateMinDists(n, s, graph);
        
        int answer = Integer.MAX_VALUE;
        
        for (int i = 1; i <= n; i++) {
            //한번도 도착한 적 없는 곳은 패스
            if (distA[i] == Integer.MAX_VALUE || distB[i] == Integer.MAX_VALUE ||
                distS[i] == Integer.MAX_VALUE) {
                continue;
            }
            
            answer = Math.min(answer, distA[i] + distB[i] + distS[i]);
        }
        
        return answer;
    }
    
    public int[] calculateMinDists(int n, int start, List<int[]>[] graph) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        
        dist[start] = 0;
        pq.offer(new int[] { start, 0 });
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int cost = current[1];
            
            if (cost > dist[node]) continue;
            
            for (int[] next : graph[node]) {
                int nextNode = next[0];
                int nextCost = cost + next[1];
                
                if (nextCost < dist[nextNode]) {
                    dist[nextNode] = nextCost;
                    pq.offer(new int[] { nextNode, nextCost });
                }
            }
        }
        
        return dist;
    }
}