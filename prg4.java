import java.util.*;

public class prg4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String data = sc.next();

        int m = data.length(), r = 0;
        while (Math.pow(2, r) < m + r + 1) r++;

        int n = m + r;
        int[] a = new int[n + 1];

        // place data bits
        for (int i = 1, j = 0; i <= n; i++)
            if ((i & (i - 1)) != 0)
                a[i] = data.charAt(j++) - '0';

        // parity calculation
        for (int i = 0; i < r; i++) {
            int p = (int) Math.pow(2, i), val = 0;
            for (int j = p; j <= n; j++)
                if (((j >> i) & 1) == 1)
                    val ^= a[j];
            a[p] = val;
        }

        for (int i = 1; i <= n; i++)
            System.out.print(a[i]);
    }
}