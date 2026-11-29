import java.net.*;
import java.io.*;
import java.util.*;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        out.println(name);

        // Receive messages
        new Thread(() -> {
            try {
                String msg;

                while ((msg = in.readLine()) != null)
                    System.out.println(msg);

            } catch (Exception e) {
                System.out.println("Disconnected");
            }
        }).start();

        // Send messages
        while (true) {
            String msg = sc.nextLine();

            if (msg.equalsIgnoreCase("/quit"))
                break;

            out.println(msg);
        }

        s.close();
        sc.close();
    }
}
