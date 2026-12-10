
import java.net.*;
import java.io.*;
import java.util.*;

class Sender {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        s.setSoTimeout(3000);
        Scanner sc = new Scanner(System.in);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int seq = 0;

        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter frame data: ");
            String data = sc.next();

            while (true) {
                System.out.println("Sending Frame " + seq);
                out.writeUTF(seq + ":" + data);
                out.flush();

                try {
                    String ack = in.readUTF();
                    if (ack.equals("ACK" + seq)) {
                        System.out.println("ACK " + seq + " received");
                        seq = 1 - seq;
                        break;
                    }
                    System.out.println("Timeout! Retransmitting...");
                } catch (SocketTimeoutException e) {
                    System.out.println("Timeout! Retransmitting...");
                }
            }
        }

        out.writeUTF("END");
        s.close();
        sc.close();
    }
}
