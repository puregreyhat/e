package SlidingWin7;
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
        int n = sc.nextInt(), win = 4;

        for (int base = 0; base < n; base += win) {
            int end = Math.min(base + win, n);
            Set<Integer> acked = new HashSet<>();

            // Send window frames
            for (int i = base; i < end; i++) {
                System.out.println("Sending Frame " + i);
                out.writeUTF("F:" + i + ":Data" + i);
            }

            while (acked.size() < end - base) {
                out.writeUTF("Q");
                String reply = in.readUTF();

                if (!reply.isEmpty())
                    for (String x : reply.split(","))
                        acked.add(Integer.parseInt(x));

                // Retransmit only missing frames
                for (int i = base; i < end; i++) {
                    if (!acked.contains(i)) {
                        System.out.println("Retransmitting Frame " + i);
                        out.writeUTF("F:" + i + ":Data" + i);
                    }
                }
            }

            System.out.println("Window completed!");
        }

        out.writeUTF("END");
        s.close();
        sc.close();
    }
}
