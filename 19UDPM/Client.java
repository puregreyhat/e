

import java.net.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket(5001);
        InetAddress ip = InetAddress.getByName("localhost");

        new Thread(() -> send(s, ip, 5000)).start();
        receive(s).start();
    }

    static void send(DatagramSocket s, InetAddress ip, int port) {
        try (Scanner sc = new Scanner(System.in)) {
            while (sc.hasNextLine()) {
                byte[] b = sc.nextLine().getBytes();
                s.send(new DatagramPacket(b, b.length, ip, port));
            }
        } catch (Exception ignored) {}
    }

    static Thread receive(DatagramSocket s) {
        Thread t = new Thread(() -> {
            try {
                while (true) {
                    byte[] b = new byte[1024];
                    DatagramPacket p = new DatagramPacket(b, b.length);
                    s.receive(p);
                    System.out.println("Peer: " + new String(p.getData(), 0, p.getLength()));
                }
            } catch (Exception ignored) {}
        });
        return t;
    }
}
