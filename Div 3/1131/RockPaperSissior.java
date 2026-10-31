import java.util.*;

public class RockPaperSissior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();

            int n = x + y + z;
            char move;

            if (x >= y && x >= z) {

                move = 'P';
            }

            else if (y >= x && y >= z) {
                move = 'R';
            }

            else {
                move = 'S';
            }

            StringBuilder ans = new StringBuilder();

            for (int i = 0; i < n; i++) {
                ans.append(move);
            }

            System.out.println(ans.toString());
        }
    }
}