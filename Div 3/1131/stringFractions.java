import java.util.*;

public class stringFractions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            String p = sc.next();
            String q = sc.next();

            int[] count = new int[26];

            for (int i = 0; i < p.length(); i++) {
                count[p.charAt(i) - 'a']++;
            }

            for (int i = 0; i < q.length(); i++) {
                count[q.charAt(i) - 'a']--;
            }

            int[] target = new int[26];
            target['s' - 'a'] = 1;
            target['i' - 'a'] = 1;
            target['x' - 'a'] = 1;

            boolean possible = true;

            for (int i = 0; i < 26; i++) {
                if (count[i] != target[i]) {
                    possible = false;
                    break;
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }
    }
}