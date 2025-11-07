import java.io.*;
import java.util.*;

public class Main {
    static final int MOD = 1_000_000_000;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int MASK_ALL = (1 << 10) - 1;
        int[][] curr = new int[10][1 << 10];
        int[][] next = new int[10][1 << 10];

        for (int i = 1; i <= 9; i++) {
            curr[i][1 << i] = 1;
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i < 10; i++) Arrays.fill(next[i], 0);

            for (int last = 0; last < 10; last++) {
                for (int mask = 0; mask <= MASK_ALL; mask++) {
                    int val = curr[last][mask];
                    if (val == 0) continue;

                    if (last > 0) {
                        int newMask = mask | (1 << (last - 1));
                        next[last - 1][newMask] = (next[last - 1][newMask] + val) % MOD;
                    }
                    if (last < 9) {
                        int newMask = mask | (1 << (last + 1));
                        next[last + 1][newMask] = (next[last + 1][newMask] + val) % MOD;
                    }
                }
            }

            int[][] tmp = curr;
            curr = next;
            next = tmp;
        }

        long ans = 0;
        for (int d = 0; d < 10; d++) {
            ans = (ans + curr[d][MASK_ALL]) % MOD;
        }

        System.out.println(ans);
    }
}