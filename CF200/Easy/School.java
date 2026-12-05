import java.util.*;

public class School {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int t = sc.nextInt();
        String s = sc.next();

        char[] queue = s.toCharArray();

        for (int second = 0; second < t; second++) {
            for (int i = 0; i < n - 1; i++) {
                if (queue[i] == 'B' && queue[i + 1] == 'G') {

                    char temp = queue[i];
                    queue[i] = queue[i + 1];
                    queue[i + 1] = temp;

                    i++;
                }
            }
        }

        System.out.println(new String(queue));
    }
}