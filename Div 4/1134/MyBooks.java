import java.util.*;

public class MyBooks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();

            TreeMap<Integer, Integer> map = new TreeMap<>();
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                map.put(x, map.getOrDefault(x, 0) + 1);
            }

            int max = map.lastKey();
            int maxCount = map.get(max);

            int k = 0;
            for (int count : map.values()) {
                k += Math.min(count, 2);
            }

            ArrayList<Integer> left = new ArrayList<>();
            ArrayList<Integer> extras = new ArrayList<>();

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int value = entry.getKey();
                int count = entry.getValue();

                if (value == max)
                    continue;

                left.add(value);

                if (count > 2) {
                    for (int i = 2; i < count; i++) {
                        extras.add(value);
                    }
                }
            }

            ArrayList<Integer> right = new ArrayList<>();
            for (int value : map.descendingKeySet()) {
                if (value == max)
                    continue;

                int count = map.get(value);

                if (count >= 2) {
                    right.add(value);
                }
            }

            out.append(k).append('\n');

            boolean first = true;

            for (int value : left) {
                if (!first)
                    out.append(' ');
                out.append(value);
                first = false;
            }

            for (int i = 0; i < maxCount; i++) {
                if (!first)
                    out.append(' ');
                out.append(max);
                first = false;
            }

            for (int value : extras) {
                if (!first)
                    out.append(' ');
                out.append(value);
                first = false;
            }

            for (int value : right) {
                if (!first)
                    out.append(' ');
                out.append(value);
                first = false;
            }

            out.append('\n');
        }

        System.out.print(out);
    }
}