import java.util.*;

public class LockandUnlock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            Arrays.sort(a);

            long median = a[n / 2];
            long cost = 0;

            for (long x : a) {
                cost += Math.abs(x - median);
            }

            long operations = a[n - 1] - a[0];

            System.out.println(cost + " " + operations);
        }
    }
}