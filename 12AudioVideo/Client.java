package AudioVideo12;

import java.net.*;
import java.nio.file.*;

class Client {
    public static void main(String args[]) throws Exception {
        try (Socket s = new Socket("localhost", 5000)) {
            Files.copy(Path.of(args[0]), s.getOutputStream());
        }

        System.out.println("File sent successfully");
    }
}
