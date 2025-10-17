import java.io.*;
import java.util.*;

public class Main {
    public static int changedCount = 0;

    private static void mergeSort(int[] a, int p, int r, int k, int[] tmp) {
        if (p < r) {
            int q = (int) Math.floor(((p + r) / 2.0));
            //왼쪽 배열 정렬
            mergeSort(a, p, q, k, tmp);
            //오른쪽 배열 정렬
            mergeSort(a, q + 1, r, k, tmp);
            merge(tmp, a, p, q, r, k);
        }
    }

    private static void merge(int[] tmp, int[] a, int p, int q, int r, int k) {
        int i = p;
        int j = q + 1;
        int t = 0;

        while (i <= q && j <= r) {
            if (a[i] <= a[j]) {
                tmp[t++] = a[i++];
            } else {
                tmp[t++] = a[j++];
            }
            //onSave(k, tmp[t-1]);
        }

        while (i <= q) {
            tmp[t++] = a[i++];
            //onSave(k, tmp[t-1]);
        }

        while (j <= r) {
            tmp[t++] = a[j++];
            //onSave(k, tmp[t-1]);
        }

        i = p;
        t = 0;

        while (i <= r) {
            a[i++] = tmp[t++];
            onSave(k, a[i-1]);
        }
    }

    private static void onSave(int k, int saved) {
        changedCount++;

        if (changedCount == k) {
            System.out.println(saved);
            System.exit(0);
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        StringTokenizer sst = new StringTokenizer(br.readLine());
        int[] array = new int[n];
        int[] tmp = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = Integer.parseInt(sst.nextToken());
        }

        mergeSort(array, 0, n-1, k, tmp);

        System.out.println(-1);
        br.close();
    }
}