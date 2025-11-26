import java.io.*;
import java.util.*;

public class Main {

    static final int MAXN = 500;
    static boolean[][] graph = new boolean[MAXN + 1][MAXN + 1];
    static int[] indegree = new int[MAXN + 1];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            int n = Integer.parseInt(br.readLine());

            int[] last = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                last[i] = Integer.parseInt(st.nextToken());
            }

            // 그래프, indegree 초기화
            for (int i = 1; i <= n; i++) {
                indegree[i] = 0;
                Arrays.fill(graph[i], 1, n + 1, false);
            }

            // 작년 순위로 완전 방향 그래프 구성 (higher -> lower)
            for (int i = 0; i < n; i++) {
                int higher = last[i];
                for (int j = i + 1; j < n; j++) {
                    int lower = last[j];
                    if (!graph[higher][lower]) {
                        graph[higher][lower] = true;
                        indegree[lower]++;
                    }
                }
            }

            int m = Integer.parseInt(br.readLine());
            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());

                // 간선 방향 뒤집기
                if (graph[a][b]) {
                    // a -> b 를 b -> a 로
                    graph[a][b] = false;
                    indegree[b]--;
                    if (!graph[b][a]) {
                        graph[b][a] = true;
                        indegree[a]++;
                    }
                } else {
                    // b -> a 를 a -> b 로
                    graph[b][a] = false;
                    indegree[a]--;
                    if (!graph[a][b]) {
                        graph[a][b] = true;
                        indegree[b]++;
                    }
                }
            }

            // 위상 정렬
            ArrayDeque<Integer> q = new ArrayDeque<>();
            for (int i = 1; i <= n; i++) {
                if (indegree[i] == 0) {
                    q.add(i);
                }
            }

            int[] result = new int[n];
            boolean ambiguous = false;
            boolean impossible = false;

            int idx = 0;
            for (; idx < n; idx++) {
                if (q.isEmpty()) {
                    // 더 뽑을 팀이 없는데 아직 다 정해지지 않음 -> 사이클
                    impossible = true;
                    break;
                }

                if (q.size() > 1) {
                    // ★ 버그 포인트 ★
                    // 여기서 "여러 정답 후보가 있다"는 것만 보고
                    // 아직 남은 노드들을 확인하지 않고 바로 ambiguous를 확정하고 빠져나감
                    ambiguous = true;
                    break; // 이 break가 미묘하게 잘못된 부분
                }

                int cur = q.poll();
                result[idx] = cur;

                for (int next = 1; next <= n; next++) {
                    if (graph[cur][next]) {
                        indegree[next]--;
                        if (indegree[next] == 0) {
                            q.add(next);
                        }
                    }
                }
            }

            if (impossible) {
                out.append("IMPOSSIBLE\n");
            } else if (ambiguous) {
                // 사실은 뒤에 사이클이 있어서 IMPOSSIBLE이어야 하는 경우에도
                // 여기로 떨어질 수 있는 미묘한 오답
                out.append("?\n");
            } else {
                for (int i = 0; i < n; i++) {
                    out.append(result[i]).append(' ');
                }
                out.append('\n');
            }
        }

        System.out.print(out);
    }
}