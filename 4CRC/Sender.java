//package 4CRC;

import java.net.*;
import java.io.*;
import java.util.*;

class Sender {
    static String crc(String data, String div) {
        data += "0".repeat(div.length() - 1);
        char[] a = data.toCharArray();

        for (int i = 0; i <= a.length - div.length(); i++)
            if (a[i] == '1')
                for (int j = 0; j < div.length(); j++)
                    a[i+j] = (a[i+j] == div.charAt(j)) ? '0' : '1';

        return new String(a).substring(a.length - div.length() + 1);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Socket s = new Socket("localhost", 5001);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        String div = "111";

        System.out.print("Enter binary data: ");
        String data = sc.next();

        String rem = crc(data, div);
        String code = data + rem;

        System.out.println("CRC: " + rem);
        System.out.println("Codeword: " + code);

        System.out.print("Introduce error? (y/n): ");
        if (sc.next().equalsIgnoreCase("y")) {
            System.out.print("Enter bit position (1-based): ");
            int p = sc.nextInt();
            char[] a = code.toCharArray();
            if (p >= 1 && p <= a.length)
                a[p-1] = a[p-1] == '0' ? '1' : '0';
            code = new String(a);
        }

        out.writeUTF(code);
        System.out.println("Data sent!");

        s.close();
        sc.close();
    }
}
