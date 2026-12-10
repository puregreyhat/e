package pr10;

import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Server IP: ");
        Socket s = new Socket(sc.nextLine(), 5000);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        while (true) {
            System.out.println("1.Send Message  2.Send File  3.Receive");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                out.writeUTF("MSG");
                out.writeUTF(sc.nextLine());
            }
            else if (ch == 2) {
                File f = new File(sc.nextLine());
                out.writeUTF("FILE");
                out.writeUTF(f.getName());
                out.writeLong(f.length());

                FileInputStream fin = new FileInputStream(f);
                byte[] b = new byte[4096];
                int n;
                while ((n = fin.read(b)) != -1)
                    out.write(b, 0, n);
                fin.close();
                out.flush();
            }
            else if (ch == 3) {
                String type = in.readUTF();
                if (type.equals("MSG"))
                    System.out.println("Server: " + in.readUTF());
                else {
                    String name = in.readUTF();
                    long size = in.readLong();
                    try (FileOutputStream fout = new FileOutputStream("received_" + name)) {
                        byte[] b = new byte[4096];
                        while (size > 0) {
                            int n = in.read(b, 0, (int)Math.min(b.length, size));
                            if (n == -1) throw new EOFException();
                            fout.write(b, 0, n);
                            size -= n;
                        }
                    }
                    System.out.println("File received!");
                }
            }
        }
    }
}