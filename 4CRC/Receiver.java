//package 4CRC;
import java.net.*;
import java.io.*;

class Receiver {
    static String crc(String data, String div) {
        char[] a = data.toCharArray();

        for (int i = 0; i <= a.length - div.length(); i++)
            if (a[i] == '1')
                for (int j = 0; j < div.length(); j++)
                    a[i+j] = (a[i+j] == div.charAt(j)) ? '0' : '1';

        return new String(a).substring(a.length - div.length() + 1);
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for sender...");

        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());

        String code = in.readUTF();
        String rem = crc(code, "101");

        System.out.println("Received Data: " + code);
        System.out.println("Remainder: " + rem);

        if (rem.equals("00"))
            System.out.println("No error detected!");
        else
            System.out.println("Error detected!");

        s.close();
        ss.close();
    }
}
