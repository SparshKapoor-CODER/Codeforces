import java.util.*;

public class Koshary2 {
    static byte[] buf = new byte[1 << 16];
    static int ptr = 0, len = 0;

    static int read() throws Exception {
        if (ptr >= len) {
            len = System.in.read(buf, 0, buf.length);
            ptr = 0;
            if (len <= 0) {
                return -1;
            }
        }
        return buf[ptr++];
    }

    static long nextLong() throws Exception {
        int c = read();
        while (c != -1 && (c < '0' || c > '9')) {
            c = read();
        }
        long x = 0;
        while (c >= '0' && c <= '9') {
            x = x * 10 + (c - '0');
            c = read();
        }
        return x;
    }

    public static void main(String[] args) throws Exception {
        long t = nextLong();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long x = nextLong();
            long k = nextLong();

            long minSum = k + k / 2;
            long maxSum = 2 * k + (k + 1) / 2;

            sb.append(x >= minSum && x <= maxSum ? "YES\n" : "NO\n");
        }
        System.out.print(sb);
    }
}
