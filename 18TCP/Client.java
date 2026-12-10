

import java.net.*;
import java.io.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> receive(in, "Server")).start();

        BufferedReader kb = new BufferedReader(
            new InputStreamReader(System.in));
        for (String msg; (msg = kb.readLine()) != null; )
            out.println(msg);
    }

    static void receive(BufferedReader in, String name) {
        try {
            for (String msg; (msg = in.readLine()) != null; )
                System.out.println(name + ": " + msg);
        } catch (IOException ignored) {}
    }
}
