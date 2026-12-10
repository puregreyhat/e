package GOnBack6;
import java.net.*;
import java.io.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for sender...");

        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int expected = 0;
        boolean drop = true;

        while (true) {
            String msg = in.readUTF();

            if (msg.equals("END")) break;

            if (msg.equals("Q")) {
                out.writeUTF("" + (expected - 1));
                continue;
            }

            String[] f = msg.split(":");
            int seq = Integer.parseInt(f[1]);

            if (seq == 2 && drop) {
                System.out.println("Frame 2 lost!");
                drop = false;
            }
            else if (seq == expected) {
                System.out.println("Received Frame " + seq);
                expected++;
            }
            else {
                System.out.println("Discarded Frame " + seq);
            }
        }

        s.close();
        ss.close();
    }
}
