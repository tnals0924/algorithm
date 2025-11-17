import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Main {
    static class Planet {
        int idx;
        int x, y, z;
        public Planet(int idx, int x, int y, int z) {
            this.idx = idx;
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    static class Edge implements Comparable<Edge> {
        int u, v;
        int cost;
        public Edge(int u, int v, int cost) {
            this.u = u;
            this.v = v;
            this.cost = cost;
        }
        @Override
        public int compareTo(Edge o) {
            return Integer.compare(this.cost, o.cost);
        }
    }

    static int[] parent;

    static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    static boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return false;
        parent[rb] = ra;
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        Planet[] planets = new Planet[N];
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            planets[i] = new Planet(i, x, y, z);
        }

        List<Edge> edges = new ArrayList<>(3 * (N - 1));

        // x 기준 정렬
        Arrays.sort(planets, Comparator.comparingInt(p -> p.x));
        for (int i = 1; i < N; i++) {
            int cost = Math.abs(planets[i].x - planets[i - 1].x);
            edges.add(new Edge(planets[i].idx, planets[i - 1].idx, cost));
        }
        // y 기준 정렬
        Arrays.sort(planets, Comparator.comparingInt(p -> p.y));
        for (int i = 1; i < N; i++) {
            int cost = Math.abs(planets[i].y - planets[i - 1].y);
            edges.add(new Edge(planets[i].idx, planets[i - 1].idx, cost));
        }
        // z 기준 정렬
        Arrays.sort(planets, Comparator.comparingInt(p -> p.z));
        for (int i = 1; i < N; i++) {
            int cost = Math.abs(planets[i].z - planets[i - 1].z);
            edges.add(new Edge(planets[i].idx, planets[i - 1].idx, cost));
        }

        parent = new int[N];
        for (int i = 0; i < N; i++) {
            parent[i] = i;
        }
        
        edges.sort(null);

        long result = 0;
        int count = 0;
        for (Edge e : edges) {
            if (union(e.u, e.v)) {
                result += e.cost;
                count++;
                if (count == N - 1) break;
            }
        }

        System.out.println(result);
    }
}