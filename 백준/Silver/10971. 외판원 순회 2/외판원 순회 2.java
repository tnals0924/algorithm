import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int[][] W;
    static boolean[] visited;
    static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        W = new int[N][N];
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                W[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        visited = new boolean[N];
        visited[0] = true; // 0번 도시에서 시작

        dfs(0, 1, 0);

        System.out.println(answer);
    }

    // now: 현재 도시, cnt: 방문한 도시 수, cost: 지금까지의 누적 비용
    private static void dfs(int now, int cnt, int cost) {
        // 가지치기: 이미 현재 최적값 이상이면 더 볼 필요 없음
        if (cost >= answer) return;

        if (cnt == N) {
            // 모든 도시 방문 완료, now -> 0 으로 돌아갈 수 있어야 함
            if (W[now][0] != 0) {
                answer = Math.min(answer, cost + W[now][0]);
            }
            return;
        }

        for (int next = 0; next < N; next++) {
            if (!visited[next] && W[now][next] != 0) {
                visited[next] = true;
                dfs(next, cnt + 1, cost + W[now][next]);
                visited[next] = false;
            }
        }
    }
}