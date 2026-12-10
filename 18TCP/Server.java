

import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> receive(in)).start();

        BufferedReader kb = new BufferedReader(
            new InputStreamReader(System.in));
        for (String msg; (msg = kb.readLine()) != null; )
            out.println(msg);
    }

    static void receive(BufferedReader in) {
        try {
            for (String msg; (msg = in.readLine()) != null; )
                System.out.println("Client: " + msg);
        } catch (IOException ignored) {}
    }
}
