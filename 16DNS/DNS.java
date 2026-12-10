import java.net.*;
import java.util.*;

class DNS {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. IP to URL");
        System.out.println("2. URL to IP");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        System.out.print("Enter IP/URL: ");
        String s = sc.next();

        InetAddress ip = InetAddress.getByName(s);

        if(ch == 1)
            System.out.println("URL: " + ip.getHostName());
        else if(ch == 2)
            System.out.println("IP Address: " + ip.getHostAddress());
        else
            System.out.println("Invalid choice");
    }
}
