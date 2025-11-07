import java.io.*;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < T; tc++) {
            long n = Long.parseLong(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());
            BigInteger s = new BigInteger(st.nextToken());
            BigInteger t = new BigInteger(st.nextToken());

            BigInteger time = BigInteger.ZERO;

            while (n > 0) {
                if ((n & 1) == 1) {
                    time = time.add(s);
                    n -= 1;
                } else {           
                    long half = n / 2;
                    BigInteger halfCost = s.multiply(BigInteger.valueOf(half));
                    time = time.add(t.min(halfCost));
                    n = half;
                }
            }
            sb.append(time).append("\n");
        }

        System.out.print(sb);
    }
}