import java.util.*;

public class MyCow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int[] freq = new int[26];
        long[][] pairs = new long[26][26];

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            for (int a = 0; a < 26; a++) {
                pairs[a][c] += freq[a];
            }
            freq[c]++;
        }

        long ans = 0;

        for (int i = 0; i < 26; i++) {
            ans = Math.max(ans, freq[i]);
        }

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                ans = Math.max(ans, pairs[i][j]);
            }
        }

        System.out.println(ans);
    }
}