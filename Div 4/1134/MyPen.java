import java.util.*;

public class MyPen {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int len = sc.nextInt();
            String str = sc.next().trim().toUpperCase();
            char crr = 'R';

            int count = 0;
            for (int i = 0; i < len; i++) {
                if (str.charAt(i) != crr) {
                    count++;
                    crr = str.charAt(i);
                }

                if (crr == 'R') {
                    crr = 'B';
                } else {
                    crr = 'R';
                }
            }
            System.out.println(count);
        }
    }
}