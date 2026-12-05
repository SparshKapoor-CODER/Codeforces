import java.util.*;

public class Dominos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int ans = 1;
            for (int i = 1; i < n; i++) {
                if (s.charAt(i) == s.charAt(0)) {
                    ans++;
                }

                else {
                    break;
                }
            }

            System.out.println(ans);
        }
    }
}