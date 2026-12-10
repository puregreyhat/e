package GOnBack6;
import java.net.*;
import java.io.*;
import java.util.*;

class Sender {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        System.out.print("Enter number of frames: ");
        int n = sc.nextInt(), base = 0, win = 4;

        while (base < n) {
            int end = Math.min(base + win, n);

            for (int i = base; i < end; i++) {
                System.out.println("Sending Frame " + i);
                out.writeUTF("F:" + i + ":Data" + i);
            }

            out.writeUTF("Q");
            int ack = Integer.parseInt(in.readUTF());

            System.out.println("ACK received: " + ack);
            base = ack + 1;
        }

        out.writeUTF("END");
        System.out.println("All frames sent successfully!");

        s.close();
        sc.close();
    }
}
