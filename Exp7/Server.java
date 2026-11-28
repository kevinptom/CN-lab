import java.net.*;
import java.io.*;
import java.util.*;

public class Server {

    static List<PrintWriter> clients =
        Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Chat Server Started...");

        while (true) {
            Socket s = ss.accept();
            System.out.println("New client connected");

            new Thread(() -> {
                PrintWriter out = null;

                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    out = new PrintWriter(s.getOutputStream(), true);

                    String name = in.readLine();
                    clients.add(out);

                    // Notify other clients
                    synchronized (clients) {
                        for (PrintWriter p : clients) {
                            if (p != out)
                                p.println(name + " joined the chat");
                        }
                    }

                    String msg;

                    while ((msg = in.readLine()) != null) {
                        synchronized (clients) {
                            for (PrintWriter p : clients) {
                                if (p != out)
                                    p.println(name + ": " + msg);
                            }
                        }
                    }

                } catch (Exception e) {
                    System.out.println("Client Disconnected");
                } finally {
                    if (out != null)
                        clients.remove(out);

                    try {
                        s.close();
                    } catch (Exception e) {}
                }

            }).start();
        }
    }
}
