package Calculator11;

import java.net.*;
import java.io.*;

class Server {
    public static void main(String args[]) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintStream out = new PrintStream(s.getOutputStream());

        String exp = in.readLine();
        String result;

        try {
            String[] a = exp.trim().split("\\s+");
            if (a.length == 2) {
                double x = Double.parseDouble(a[1]);
                double r = switch (a[0].toLowerCase()) {
                    case "sin" -> Math.sin(Math.toRadians(x));
                    case "cos" -> Math.cos(Math.toRadians(x));
                    case "tan" -> Math.tan(Math.toRadians(x));
                    default -> throw new IllegalArgumentException();
                };
                result = String.valueOf(r);
            } else if (a.length == 3) {
                double x = Double.parseDouble(a[0]);
                double y = Double.parseDouble(a[2]);
                result = String.valueOf(switch (a[1]) {
                    case "+" -> x + y;
                    case "-" -> x - y;
                    case "*" -> x * y;
                    case "/" -> x / y;
                    default -> throw new IllegalArgumentException();
                });
            } else throw new IllegalArgumentException();
        } catch(Exception e) {
            result = "Invalid Input";
        }

        out.println(result);
        s.close();
        ss.close();
    }
}
