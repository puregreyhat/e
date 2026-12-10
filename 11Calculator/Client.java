package Calculator11;

import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String args[]) throws Exception {
        Socket s = new Socket("localhost", 5000);

        PrintStream out = new PrintStream(s.getOutputStream());
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("1. Arithmetic");
            System.out.println("2. Trigonometry");
            int ch = sc.nextInt();

            if(ch == 1) {
                System.out.println("Enter: number operator number");
                out.println(sc.next()+" "+sc.next()+" "+sc.next());
            } else {
                System.out.println("Enter sin/cos/tan and angle:");
                out.println(sc.next()+" "+sc.next());
            }

            System.out.println("Result: " + in.readLine());
        }
        s.close();
    }
}
