import java.util.*;

public class Multiset {
    static void add(int[] bit, int n, int idx, int delta) {
        while (idx <= n) {
            bit[idx] += delta;
            idx += idx & -idx;
        }
    }

    static int kth(int[] bit, int n, int k) {
        int idx = 0;
        int step = Integer.highestOneBit(n);
        for (; step > 0; step >>= 1) {
            int next = idx + step;
            if (next <= n && bit[next] < k) {
                idx = next;
                k -= bit[next];
            }
        }
        return idx + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        int[] bit = new int[n + 2];

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            bit[x]++;
        }

        for (int i = 1; i <= n; i++) {
            int j = i + (i & -i);
            if (j <= n) {
                bit[j] += bit[i];
            }
        }

        int total = n;

        for (int i = 0; i < q; i++) {
            int k = sc.nextInt();
            if (k > 0) {
                add(bit, n, k, 1);
                total++;
            }

            else {
                int order = -k;
                int value = kth(bit, n, order);
                add(bit, n, value, -1);
                total--;
            }
        }

        if (total == 0) {
            System.out.println(0);
        }

        else {
            System.out.println(kth(bit, n, 1));
        }
    }
}