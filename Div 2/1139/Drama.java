import java.util.*;

public class Drama {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        final int INF = 1000000000;

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] counts = new int[128];
            int totalOR = 0;

            for (int i = 0; i < n; i++) {
                int v = sc.nextInt();
                counts[v]++;
                totalOR |= v;
            }

            int envy = INF;

            for (int h = 0; h < 7; h++) {
                if ((totalOR & (1 << h)) == 0) {
                    continue;
                }

                int cost0 = 0;
                int A_or = 0;
                int B_or = 0;

                for (int v = 0; v < 128; v++) {
                    if (counts[v] == 0) {
                        continue;
                    }
                    if ((v & (1 << h)) != 0) {
                        cost0 += counts[v];
                        A_or |= v;
                    } else {
                        B_or |= v;
                    }
                }

                int D = B_or & ~A_or;
                D &= ~((1 << (h + 1)) - 1);

                if (D == 0) {
                    if (cost0 < n && cost0 < envy) {
                        envy = cost0;
                    }
                    continue;
                }

                int[] dp = new int[128];
                Arrays.fill(dp, INF);
                dp[0] = 0;

                for (int v = 0; v < 128; v++) {
                    if (counts[v] == 0) {
                        continue;
                    }
                    if ((v & (1 << h)) != 0) {
                        continue;
                    }

                    int mask = v;
                    for (int m = 127; m >= 0; m--) {
                        if (dp[m] == INF) {
                            continue;
                        }
                        int nm = m | mask;
                        if (dp[nm] > dp[m] + 1) {
                            dp[nm] = dp[m] + 1;
                        }
                    }
                }

                int add = INF;
                for (int m = 0; m < 128; m++) {
                    if ((m & D) == D) {
                        if (dp[m] < add) {
                            add = dp[m];
                        }
                    }
                }

                if (add != INF) {
                    int totalCost = cost0 + add;
                    if (totalCost < n && totalCost < envy) {
                        envy = totalCost;
                    }
                }
            }

            if (envy == INF || envy >= n) {
                sb.append("0\n");
            }

            else {
                sb.append(n - envy).append('\n');
            }
        }

        System.out.print(sb);
    }
}