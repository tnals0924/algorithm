import java.io.*;
import java.util.*;

public class Main {

    static final int INF = 1_000_000_000;
    static final int[] dx = {1, -1, 0, 0};
    static final int[] dy = {0, 0, 1, -1};

    static class Node {
        int x, y;
        Node(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    // 간단 nextInt (FastScanner 말고 BufferedReader + StringTokenizer)
    static StringTokenizer st;
    static int nextInt(BufferedReader br) throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return -1;
            st = new StringTokenizer(line);
        }
        return Integer.parseInt(st.nextToken());
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = nextInt(br);

        for (int tc = 0; tc < T; tc++) {
            int R = nextInt(br);
            int C = nextInt(br);

            int[][] arr = new int[R][C];
            for (int i = 0; i < R; i++) {
                for (int j = 0; j < C; j++) {
                    arr[i][j] = nextInt(br);   // 0 = 빈칸, 1 = 울타리
                }
            }

            int[][] dist = new int[R][C];
            for (int i = 0; i < R; i++) {
                Arrays.fill(dist[i], INF);
            }

            Deque<Node> dq = new ArrayDeque<>();

            // 테두리 모든 칸을 시작점으로 (바깥에서 바로 들어오는 느낌)
            // 해당 칸이 울타리면 1개 부수고 들어오는 것, 빈칸이면 0
            // 중복(모서리) 처리는 dist 비교로 자연스럽게 해결
            for (int x = 0; x < C; x++) {
                // 위쪽 행
                int y = 0;
                int cost = arr[y][x];
                if (cost < dist[y][x]) {
                    dist[y][x] = cost;
                    if (cost == 0) dq.addFirst(new Node(x, y));
                    else dq.addLast(new Node(x, y));
                }
                // 아래쪽 행
                y = R - 1;
                cost = arr[y][x];
                if (cost < dist[y][x]) {
                    dist[y][x] = cost;
                    if (cost == 0) dq.addFirst(new Node(x, y));
                    else dq.addLast(new Node(x, y));
                }
            }
            for (int y = 0; y < R; y++) {
                // 왼쪽 열
                int x = 0;
                int cost = arr[y][x];
                if (cost < dist[y][x]) {
                    dist[y][x] = cost;
                    if (cost == 0) dq.addFirst(new Node(x, y));
                    else dq.addLast(new Node(x, y));
                }
                // 오른쪽 열
                x = C - 1;
                cost = arr[y][x];
                if (cost < dist[y][x]) {
                    dist[y][x] = cost;
                    if (cost == 0) dq.addFirst(new Node(x, y));
                    else dq.addLast(new Node(x, y));
                }
            }

            // 0-1 BFS
            while (!dq.isEmpty()) {
                Node cur = dq.pollFirst();
                int x = cur.x;
                int y = cur.y;
                int curD = dist[y][x];

                for (int dir = 0; dir < 4; dir++) {
                    int nx = x + dx[dir];
                    int ny = y + dy[dir];
                    if (nx < 0 || nx >= C || ny < 0 || ny >= R) continue;

                    int w = (arr[ny][nx] == 1) ? 1 : 0; // 울타리면 1, 빈칸이면 0
                    int nd = curD + w;
                    if (nd < dist[ny][nx]) {
                        dist[ny][nx] = nd;
                        if (w == 0) dq.addFirst(new Node(nx, ny));
                        else dq.addLast(new Node(nx, ny));
                    }
                }
            }

            // 빈칸(0)들 중에서 최대 보안 레벨(=부숴야 할 울타리 수) 찾기
            int maxFence = 0;
            for (int y = 0; y < R; y++) {
                for (int x = 0; x < C; x++) {
                    if (arr[y][x] == 0) {
                        if (dist[y][x] > maxFence) {
                            maxFence = dist[y][x];
                        }
                    }
                }
            }

            // 그 보안 레벨을 가지는 빈칸의 개수 세기
            int count = 0;
            for (int y = 0; y < R; y++) {
                for (int x = 0; x < C; x++) {
                    if (arr[y][x] == 0 && dist[y][x] == maxFence) {
                        count++;
                    }
                }
            }

            sb.append(maxFence).append(' ').append(count).append('\n');
        }

        System.out.print(sb.toString());
    }
}