import java.util.*;

public class Beautiful_Sequence {

    static List<Integer> buildEvenMore(int a, int b, int c, int d, int lastEven) {
        int even = a + c;
        int odd = b + d;

        if (even != odd + 1) {
            return null;
        }

        List<Integer> res = new ArrayList<>();

        if (d > 0) {
            if (c < d + 1) {
                return null;
            }

            if (lastEven == 2) {
                int extraZeros = a;
                int extraTwos = c - (d + 1);

                for (int i = 0; i < extraZeros; i++) {
                    res.add(0);
                    res.add(1);
                }

                for (int i = 0; i < extraTwos; i++) {
                    res.add(2);
                    res.add(1);
                }

                res.add(2);
                for (int i = 0; i < d; i++) {
                    res.add(3);
                    res.add(2);
                }
                return res;
            }

            if (lastEven == 0) {
                if (a == 0) {
                    return null;
                }

                int otherZeros = a - 1;
                int extraTwos = c - (d + 1);

                for (int i = 0; i < otherZeros; i++) {
                    res.add(0);
                    res.add(1);
                }

                for (int i = 0; i < extraTwos; i++) {
                    res.add(2);
                    res.add(1);
                }

                res.add(2);
                for (int i = 0; i < d; i++) {
                    res.add(3);
                    res.add(2);
                }

                res.add(1);
                res.add(0);
                return res;
            }

            return null;
        }

        if (lastEven == 0 && a == 0) {
            return null;
        }
        if (lastEven == 2 && c == 0) {
            return null;
        }

        List<Integer> evens = new ArrayList<>();

        int zeros = a;
        int twos = c;

        if (lastEven == 0)
            zeros--;
        else
            twos--;

        for (int i = 0; i < zeros; i++)
            evens.add(0);
        for (int i = 0; i < twos; i++)
            evens.add(2);
        evens.add(lastEven);

        res.add(evens.get(0));
        for (int i = 1; i < evens.size(); i++) {
            res.add(1);
            res.add(evens.get(i));
        }

        return res;
    }

    static List<Integer> buildOddMore(int a, int b, int c, int d, int lastOdd) {
        int even = a + c;
        int odd = b + d;

        if (odd != even + 1)
            return null;

        List<Integer> res = new ArrayList<>();

        if (a > 0) {
            if (b < a + 1)
                return null;

            if (lastOdd == 1) {
                int extraOnes = b - (a + 1);
                int threes = d;

                for (int i = 0; i < extraOnes; i++) {
                    res.add(1);
                    res.add(2);
                }
                for (int i = 0; i < threes; i++) {
                    res.add(3);
                    res.add(2);
                }

                res.add(1);
                for (int i = 0; i < a; i++) {
                    res.add(0);
                    res.add(1);
                }
                return res;
            }

            if (lastOdd == 3) {
                if (d == 0) {
                    return null;
                }

                int extraOnes = b - (a + 1);
                int otherThrees = d - 1;

                for (int i = 0; i < extraOnes; i++) {
                    res.add(1);
                    res.add(2);
                }

                for (int i = 0; i < otherThrees; i++) {
                    res.add(3);
                    res.add(2);
                }

                res.add(1);
                for (int i = 0; i < a; i++) {
                    res.add(0);
                    res.add(1);
                }

                res.add(2);
                res.add(3);
                return res;
            }

            return null;
        }

        if (lastOdd == 1 && b == 0) {
            return null;
        }
        if (lastOdd == 3 && d == 0) {
            return null;
        }

        List<Integer> odds = new ArrayList<>();

        int ones = b;
        int threes = d;

        if (lastOdd == 1) {
            ones--;
        } else {
            threes--;
        }

        for (int i = 0; i < ones; i++) {
            odds.add(1);
        }

        for (int i = 0; i < threes; i++) {
            odds.add(3);
        }
        odds.add(lastOdd);

        res.add(odds.get(0));
        for (int i = 1; i < odds.size(); i++) {
            res.add(2);
            res.add(odds.get(i));
        }

        return res;
    }

    static List<Integer> equalStartEven(int a, int b, int c, int d) {
        if (b > 0) {
            int nb = b - 1;

            if (a > 0) {
                List<Integer> res = buildEvenMore(a, nb, c, d, 0);
                if (res != null) {
                    res.add(1);
                    return res;
                }
            }

            if (c > 0) {
                List<Integer> res = buildEvenMore(a, nb, c, d, 2);
                if (res != null) {
                    res.add(1);
                    return res;
                }
            }
        }

        if (d > 0) {
            int nd = d - 1;

            if (c > 0) {
                List<Integer> res = buildEvenMore(a, b, c, nd, 2);
                if (res != null) {
                    res.add(3);
                    return res;
                }
            }
        }

        return null;
    }

    static List<Integer> equalStartOdd(int a, int b, int c, int d) {
        if (a > 0) {
            int na = a - 1;

            if (b > 0) {
                List<Integer> res = buildOddMore(na, b, c, d, 1);
                if (res != null) {
                    res.add(0);
                    return res;
                }
            }
        }

        if (c > 0) {
            int nc = c - 1;

            if (b > 0) {
                List<Integer> res = buildOddMore(a, b, nc, d, 1);
                if (res != null) {
                    res.add(2);
                    return res;
                }
            }

            if (d > 0) {
                List<Integer> res = buildOddMore(a, b, nc, d, 3);
                if (res != null) {
                    res.add(2);
                    return res;
                }
            }
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int even = a + c;
        int odd = b + d;

        List<Integer> answer = null;

        if (even == odd + 1) {
            if (a > 0) {
                answer = buildEvenMore(a, b, c, d, 0);
            }
            if (answer == null && c > 0) {
                answer = buildEvenMore(a, b, c, d, 2);
            }
        }

        else if (odd == even + 1) {
            if (b > 0) {
                answer = buildOddMore(a, b, c, d, 1);
            }
            if (answer == null && d > 0) {
                answer = buildOddMore(a, b, c, d, 3);
            }
        }

        else if (even == odd) {
            answer = equalStartEven(a, b, c, d);
            if (answer == null) {
                answer = equalStartOdd(a, b, c, d);
            }
        }

        if (answer == null) {
            System.out.println("NO");
        }

        else {
            System.out.println("YES");
            for (int i = 0; i < answer.size(); i++) {
                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(answer.get(i));
            }
            System.out.println();
        }
    }
}