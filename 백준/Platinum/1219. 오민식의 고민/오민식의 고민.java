import java.io.*;
import java.util.*;

public class Main {

    static class Edge {
        int from, to;
        int cost;
        Edge(int from, int to, int cost) {
            this.from = from;
            this.to = to;
            this.cost = cost;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());   // 도시 수
        int S = Integer.parseInt(st.nextToken());   // 시작 도시
        int E = Integer.parseInt(st.nextToken());   // 도착 도시
        int M = Integer.parseInt(st.nextToken());   // 교통 수단 개수

        List<Edge> edges = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());
            edges.add(new Edge(from, to, cost));
            adj.get(from).add(to);  // 무한 수익 사이클 전파용
        }

        // 각 도시에서 벌 수 있는 돈
        long[] earn = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            earn[i] = Long.parseLong(st.nextToken());
        }

        final long NEG_INF = Long.MIN_VALUE;
        long[] dist = new long[N];
        Arrays.fill(dist, NEG_INF);
        dist[S] = earn[S];  // 시작 도시에서도 돈을 벌고 시작

        // 1. Bellman-Ford: N-1번 완화
        for (int i = 0; i < N - 1; i++) {
            boolean updated = false;
            for (Edge e : edges) {
                if (dist[e.from] == NEG_INF) continue;
                long nextMoney = dist[e.from] - e.cost + earn[e.to];
                if (dist[e.to] < nextMoney) {
                    dist[e.to] = nextMoney;
                    updated = true;
                }
            }
            if (!updated) break; // 더 이상 갱신 안 되면 조기 종료
        }

        // 2. 추가 완화로 양의 사이클 영향 받는 정점 찾기
        boolean[] inPositiveCycle = new boolean[N];
        for (Edge e : edges) {
            if (dist[e.from] == NEG_INF) continue;
            long nextMoney = dist[e.from] - e.cost + earn[e.to];
            if (dist[e.to] < nextMoney) {
                inPositiveCycle[e.to] = true;
            }
        }

        // 3. 양의 사이클에서 출발해 도착 도시까지 갈 수 있는지 BFS
        boolean infinite = false;
        if (hasPathToEnd(adj, inPositiveCycle, E)) {
            infinite = true;
        }

        if (dist[E] == NEG_INF) {
            // 도착 자체가 불가능
            System.out.println("gg");
        } else if (infinite) {
            // 무한히 돈 벌 수 있음
            System.out.println("Gee");
        } else {
            // 유한한 최대 돈
            System.out.println(dist[E]);
        }
    }

    private static boolean hasPathToEnd(List<List<Integer>> adj, boolean[] startNodes, int end) {
        int N = adj.size();
        boolean[] visited = new boolean[N];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < N; i++) {
            if (startNodes[i]) {
                q.add(i);
                visited[i] = true;
            }
        }

        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == end) return true;
            for (int next : adj.get(cur)) {
                if (!visited[next]) {
                    visited[next] = true;
                    q.add(next);
                }
            }
        }
        return false;
    }
}