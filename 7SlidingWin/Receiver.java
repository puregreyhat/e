package SlidingWin7;


import java.net.*;
import java.io.*;
import java.util.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for sender...");

        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        Set<Integer> acked = new HashSet<>();
        Map<Integer, String> buffer = new TreeMap<>();
        int expected = 0;
        boolean drop = true;

        while (true) {
            String msg = in.readUTF();

            if (msg.equals("END")) break;

            if (msg.equals("Q")) {
                StringBuilder a = new StringBuilder();
                for (int x : acked) {
                    if (a.length() > 0) a.append(",");
                    a.append(x);
                }
                out.writeUTF(a.toString());
                acked.clear();
                continue;
            }

            String[] f = msg.split(":");
            int seq = Integer.parseInt(f[1]);

            if (seq == 2 && drop) {
                System.out.println("Frame 2 lost!");
                drop = false;
                continue;
            }

            acked.add(seq);
            buffer.put(seq, f[2]);

            if (seq > expected)
                System.out.println("Frame " + seq + " buffered");
            else
                System.out.println("Frame " + seq + " received");

            while (buffer.containsKey(expected)) {
                System.out.println("Delivered Frame " + expected);
                buffer.remove(expected++);
            }
        }

        s.close();
        ss.close();
    }
}
