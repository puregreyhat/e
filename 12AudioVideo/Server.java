package AudioVideo12;

import java.net.*;
import java.nio.file.*;

class Server {
    public static void main(String args[]) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for client...");
        String name = args.length == 0 ? "received.data" : "received_" + args[0];
        try (Socket s = ss.accept()) {
            Files.copy(s.getInputStream(), Path.of(name), StandardCopyOption.REPLACE_EXISTING);
        }

        System.out.println("File received successfully");
        ss.close();
    }
}
