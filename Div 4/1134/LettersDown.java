import java.util.*;

public class LettersDown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            boolean[] need = new boolean[27];

            for (int i = 0; i < n / 2; i++) {
                int u = s.charAt(i) - 'a' + 1;
                int v = s.charAt(n - 1 - i) - 'a' + 1;

                if (u == v) {
                    continue;
                }

                int L = Math.min(u, v);
                int R = Math.max(u, v);

                for (int c = L + 1; c <= R; c++) {
                    need[c] = true;
                }
            }

            int ans = 0;
            for (int c = 2; c <= 26; c++) {
                if (need[c]) {
                    ans++;
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}