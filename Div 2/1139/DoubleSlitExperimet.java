import java.util.*;

public class DoubleSlitExperimet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            long[] pref = new long[n + 1];

            for (int i = 1; i <= n; i++) {
                pref[i] = pref[i - 1] + sc.nextLong();
            }

            long total = pref[n];

            HashMap<Long, Integer> freq = new HashMap<>();
            for (int j = 2; j <= n - 1; j++) {
                freq.merge(pref[j], 1, Integer::sum);
            }

            long ans = 0;

            for (int i = 1; i <= n - 2; i++) {
                long firstSum = pref[i];

                if (firstSum == -1) {
                    if (total == -1) {

                        ans += n - i - 1;
                    }
                }

                else {

                    long numerator = firstSum * (total + 1);
                    long denominator = firstSum + 1;

                    if (numerator % denominator == 0) {
                        long target = numerator / denominator;
                        ans += freq.getOrDefault(target, 0);
                    }
                }

                long removeValue = pref[i + 1];
                int count = freq.get(removeValue);
                if (count == 1) {
                    freq.remove(removeValue);
                }

                else {
                    freq.put(removeValue, count - 1);
                }
            }

            System.out.println(ans);
        }
    }
}