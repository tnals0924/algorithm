import java.util.*;
import java.io.*;

public class Main {
    public static int changedCount = 0;

    private static int partition(int[] a, int p, int r, int k) {
        int x = a[r];
        int i = p - 1;

        for (int j = p; j < r; j++) {
            if (a[j] <= x) {
                i++;
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                onSave(a, k, a[i], a[j]);
            }
        }

        if (i + 1 != r) {
            int tmp = a[i + 1];
            a[i + 1] = a[r];
            a[r] = tmp;
            onSave(a, k, a[i + 1], a[r]);
        }

        return i + 1;
    }

    private static void quickSort(int[] a, int p, int r, int k) {
        if (p < r) {
            int q = partition(a, p, r, k);
            quickSort(a, p, q - 1, k);
            quickSort(a, q + 1, r, k);
        }
    }

    private static void onSave(int[] array, int k, int a, int b) {
        changedCount++;
//        System.out.println("changedCount: " + changedCount);
//
//        System.out.print("array:");
//        for (int j : array) {
//            System.out.print(" " + j);
//        }
//        System.out.print("\n");

        if (changedCount == k) {
            System.out.println(Math.min(a, b) + " " + Math.max(a, b));
            System.exit(0);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        StringTokenizer arraySt = new StringTokenizer(br.readLine());
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = Integer.parseInt(arraySt.nextToken());
        }

        quickSort(array, 0, n - 1, k);
        System.out.println(-1);
        br.close();
    }
}
