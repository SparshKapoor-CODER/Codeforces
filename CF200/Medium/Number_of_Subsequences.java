import java.util.*;

public class Number_of_Subsequences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int M = 1_000_000_007;

        int n = sc.nextInt();
        String s = sc.next();

        long a = 0, ab = 0, abc = 0;
        long total = 1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == 'a') {
                a = (a + total) % M;
            }

            else if (c == 'b') {
                ab = (ab + a) % M;
            }

            else if (c == 'c') {
                abc = (abc + ab) % M;
            }

            else { // '?'
                long newA = (3 * a + total) % M;
                long newAb = (3 * ab + a) % M;
                long newAbc = (3 * abc + ab) % M;
                a = newA;
                ab = newAb;
                abc = newAbc;
                total = (3 * total) % M;
            }
        }

        System.out.println(abc);
    }
}