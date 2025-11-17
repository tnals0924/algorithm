import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    static int N, M;
    static int[][] map;
    static int[][] group;
    static Map<Integer, Integer> groupSize = new HashMap<>();
    static int[] dx = { -1, 0, 1, 0 };
    static int[] dy = { 0, 1, 0, -1 };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        group = new int[N][M];

        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                map[i][j] = line.charAt(j) - '0';
            }
        }

        int groupNum = 1;
        // 0칸 영역 탐색
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 0 && group[i][j] == 0) {
                    int size = bfs(i, j, groupNum);
                    groupSize.put(groupNum, size);
                    groupNum++;
                }
            }
        }

        // 결과 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 1) {
                    Set<Integer> nearGroups = new HashSet<>();
                    int sum = 1; 
                    for (int d = 0; d < 4; d++) {
                        int nx = i + dx[d];
                        int ny = j + dy[d];
                        if (nx >= 0 && ny >= 0 && nx < N && ny < M) {
                            int g = group[nx][ny];
                            if (g > 0 && !nearGroups.contains(g)) {
                                nearGroups.add(g);
                                sum += groupSize.get(g);
                            }
                        }
                    }
                    sb.append(sum % 10);
                } else {
                    sb.append('0');
                }
            }
            sb.append('\n');
        }

        System.out.print(sb.toString());
        br.close();
    }

    static int bfs(int sx, int sy, int gNum) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sx, sy});
        group[sx][sy] = gNum;
        int cnt = 1;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0], y = cur[1];
            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];
                if (nx >= 0 && ny >= 0 && nx < N && ny < M) {
                    if (map[nx][ny] == 0 && group[nx][ny] == 0) {
                        group[nx][ny] = gNum;
                        cnt++;
                        queue.add(new int[]{nx, ny});
                    }
                }
            }
        }

        return cnt;
    }
}