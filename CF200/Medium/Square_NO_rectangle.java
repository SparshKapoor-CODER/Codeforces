import java.util.*;

public class Square_NO_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] h = new int[n];

        for (int i = 0; i < n; i++) {
            h[i] = sc.nextInt();
        }

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            while (top > 0 && h[stack[top - 1]] >= h[i]) {
                top--;
            }
            left[i] = (top == 0) ? -1 : stack[top - 1];
            stack[top++] = i;
        }

        top = 0;

        for (int i = n - 1; i >= 0; i--) {
            while (top > 0 && h[stack[top - 1]] >= h[i]) {
                top--;
            }
            right[i] = (top == 0) ? n : stack[top - 1];
            stack[top++] = i;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            long width = (long) right[i] - left[i] - 1;
            long side = Math.min((long) h[i], width);
            ans = Math.max(ans, side);
        }

        System.out.println(ans);
    }
}