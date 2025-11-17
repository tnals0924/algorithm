import java.io.*;
import java.util.*;

public class Main {
    static int[] parent;
    static int[] candy;
    static int[] groupSize;
    static int[] groupCandy;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken()); 
        int K = Integer.parseInt(st.nextToken()); 
        
        candy = new int[N + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            candy[i] = Integer.parseInt(st.nextToken());
        }
        
        parent = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            parent[i] = i;
        }
        
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            union(a, b);
        }
        
        groupSize = new int[N + 1];
        groupCandy = new int[N + 1];
        
        for (int i = 1; i <= N; i++) {
            int root = find(i);
            groupSize[root]++;
            groupCandy[root] += candy[i];
        }
        
        List<int[]> groups = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            if (groupSize[i] > 0) {
                groups.add(new int[]{groupSize[i], groupCandy[i]});
            }
        }
        
        int[] dp = new int[K];
        
        for (int[] group : groups) {
            int size = group[0];
            int candyAmount = group[1];
            
            for (int i = K - 1; i >= size; i--) {
                dp[i] = Math.max(dp[i], dp[i - size] + candyAmount);
            }
        }
        
        int maxCandy = 0;
        for (int i = 0; i < K; i++) {
            maxCandy = Math.max(maxCandy, dp[i]);
        }
        
        System.out.println(maxCandy);
    }
    
    static int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    
    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        
        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }
}