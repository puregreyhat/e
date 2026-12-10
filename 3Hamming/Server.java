
import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());

        String str = in.readUTF();
        int[] a = new int[str.length() + 1];

        for (int i = 1; i < a.length; i++)
            a[i] = str.charAt(i - 1) - '0';

        int error = 0;
        for (int p = 1; p < a.length; p *= 2) {
            int x = 0;
            for (int i = 1; i < a.length; i++)
                if ((i & p) != 0) x ^= a[i];
            if (x != 0) error += p;
        }

        if (error > 0 && error < a.length) {
            System.out.println("Error at bit: " + error);
            a[error] ^= 1;
            System.out.println("Error corrected!");
        } else if (error == 0) {
            System.out.println("No error!");
        } else {
            System.out.println("Invalid syndrome!");
            s.close();
            ss.close();
            return;
        }

        StringBuilder data = new StringBuilder();
        for (int i = 1; i < a.length; i++)
            if ((i & (i - 1)) != 0) data.append(a[i]);

        int ascii = Integer.parseInt(data.toString(), 2);
        System.out.println("Original character: " + (char) ascii);

        s.close();
        ss.close();
    }
}

