package UDP13;

import java.net.*;
import java.io.*;

class Sender {
    public static void main(String args[]) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getByName(args[0]);

        File file = new File(args[1]);

        byte name[] = file.getName().getBytes();
        ds.send(new DatagramPacket(name, name.length, ip, 5000));

        FileInputStream f = new FileInputStream(file);
        byte b[] = new byte[60000];
        int n;

        while((n = f.read(b)) != -1) {
            ds.send(new DatagramPacket(b, n, ip, 5000));
        }

        ds.send(new DatagramPacket(new byte[0], 0, ip, 5000));

        f.close();
        ds.close();

        System.out.println("File sent successfully!");
    }
}
