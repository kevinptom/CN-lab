import java.net.*;
import java.io.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);
        System.out.println("Connected to Server");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        // Receive messages
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println("Received: " + msg);
            } catch (Exception e) {}
        }).start();

        // Send messages
        Scanner sc = new Scanner(System.in);

        while (true) {
            String msg = sc.nextLine();
            if (msg.equalsIgnoreCase("/quit")) break;
            out.println(msg);
        }

        s.close();
        sc.close();
    }
}
