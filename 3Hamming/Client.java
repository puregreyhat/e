
import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Socket s = new Socket("localhost", 5001);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);

        String data = String.format("%8s",
            Integer.toBinaryString(ch)).replace(' ', '0');

        int m = 8, r = 4, n = m + r;
        int[] a = new int[n + 1];

        int j = 0;
        for (int i = 1; i <= n; i++)
            if ((i & (i - 1)) != 0)
                a[i] = data.charAt(j++) - '0';

        for (int p = 1; p <= n; p *= 2) {
            int x = 0;
            for (int i = 1; i <= n; i++)
                if ((i & p) != 0) x ^= a[i];
            a[p] = x;
        }

        StringBuilder code = new StringBuilder();
        for (int i = 1; i <= n; i++) code.append(a[i]);

        System.out.println("Hamming Code: " + code);

        System.out.print("Enter error position (0 for none): ");
        int pos = sc.nextInt();

        if (pos >= 1 && pos <= n)
            a[pos] ^= 1;

        code.setLength(0);
        for (int i = 1; i <= n; i++) code.append(a[i]);

        out.writeUTF(code.toString());
        System.out.println("Data sent!");

        s.close();
        sc.close();
    }
}
