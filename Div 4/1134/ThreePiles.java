import java.util.*;

public class ThreePiles {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if (a + b + c < 3 || (a + b + c) % 3 != 0) {
                System.out.println("NO");
            }

            else if (((a == b + 2) && (a == c + 1)) || ((b == a + 2) && (b == c + 1))
                    || ((c == a + 2) && (c == b + 1))) {
                System.out.println("YES");
            }

            else {
                System.out.println("NO");
            }
        }
    }
}