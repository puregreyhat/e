
import java.net.*;
import java.io.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for sender...");

        Socket s = ss.accept();
        s.setSoTimeout(5000);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int expected = 0;
        boolean drop = true;

        while (true) {
            try {
                String msg = in.readUTF();
                if (msg.equals("END")) break;

                int seq = Integer.parseInt(msg.substring(0, 1));
                String data = msg.substring(2);

                if (drop) {
                    System.out.println("Simulating lost frame " + seq);
                    drop = false;
                    continue;
                }

                if (seq == expected) {
                    System.out.println("Received Frame " + seq + ": " + data);
                    out.writeUTF("ACK" + seq);
                    out.flush();
                    expected = 1 - expected;
                } else {
                    System.out.println("Duplicate frame " + seq);
                    out.writeUTF("ACK" + (1 - expected));
                    out.flush();
                }

            } catch (SocketTimeoutException e) {
                System.out.println("Waiting for retransmission...");
            }
        }

        s.close();
        ss.close();
    }
}
