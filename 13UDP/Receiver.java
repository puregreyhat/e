package UDP13;

import java.net.*;
import java.io.*;

class Receiver {
    public static void main(String args[]) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        byte b[] = new byte[60000];

        System.out.println("Waiting for file...");

        DatagramPacket dp = new DatagramPacket(b, b.length);
        ds.receive(dp);

        String name = new String(dp.getData(), 0, dp.getLength());
        FileOutputStream f = new FileOutputStream("received_" + name);

        while(true) {
            dp = new DatagramPacket(b, b.length);
            ds.receive(dp);
            if(dp.getLength() == 0) break;
            f.write(dp.getData(), 0, dp.getLength());
        }

        f.close();
        ds.close();
        System.out.println("File received successfully!");
    }
}
