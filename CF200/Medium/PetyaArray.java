import java.util.*;

public class PetyaArray {

    static class Fenwick {
        int n;
        long[] bit;

        Fenwick(int n) {
            this.n = n;
            bit = new long[n + 1];
        }

        void add(int idx, long val) {
            while (idx <= n) {
                bit[idx] += val;
                idx += idx & -idx;
            }
        }

        long sum(int idx) {
            long res = 0;
            while (idx > 0) {
                res += bit[idx];
                idx -= idx & -idx;
            }
            return res;
        }
    }

    static int lowerBound(long[] arr, int m, long x) {
        int l = 0, r = m;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (arr[mid] < x) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    static int upperBound(long[] arr, int m, long x) {
        int l = 0, r = m;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (arr[mid] <= x) {

                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long t = sc.nextLong();

        long[] pref = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            pref[i] = pref[i - 1] + sc.nextInt();
        }

        long[] vals = pref.clone();
        Arrays.sort(vals);

        int m = 0;
        for (int i = 0; i < vals.length; i++) {
            if (i == 0 || vals[i] != vals[i - 1]) {
                vals[m++] = vals[i];
            }
        }

        Fenwick bit = new Fenwick(m);

        int firstIdx = lowerBound(vals, m, pref[0]) + 1;
        bit.add(firstIdx, 1);

        long ans = 0;

        for (int i = 1; i <= n; i++) {
            long need = pref[i] - t;

            int cntLe = upperBound(vals, m, need);
            long lessOrEqual = bit.sum(cntLe);

            ans += i - lessOrEqual;

            int idx = lowerBound(vals, m, pref[i]) + 1;
            bit.add(idx, 1);
        }

        System.out.println(ans);
    }
}