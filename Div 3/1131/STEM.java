import java.util.*;

public class STEM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            long sum = 0;
            boolean allOnes = true;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                sum += a[i];

                if (a[i] != 1) {
                    allOnes = false;
                }
            }

            if (allOnes) {
                System.out.println(-1);
                continue;
            }

            boolean hasInterior = false;

            for (int i = 1; i < n - 1; i++) {
                if (a[i] >= 2) {
                    hasInterior = true;
                    break;
                }
            }

            long ans;
            if (hasInterior) {
                ans = sum - 1;
            }

            else {
                ans = sum - n + 1;
            }

            System.out.println(ans);
        }
    }
}