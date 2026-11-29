import java.net.*;
import java.util.*;

public class TimeServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Time Server Started...");

        while (true) {
            byte[] data = new byte[1024];

            DatagramPacket dp = new DatagramPacket(data, data.length);
            ds.receive(dp);

            new Thread(() -> {
                try {
                    String time = new Date().toString();

                    byte[] sendData = time.getBytes();

                    DatagramPacket reply = new DatagramPacket(
                        sendData, sendData.length,
                        dp.getAddress(), dp.getPort());

                    ds.send(reply);

                    System.out.println("Time sent: " + time);

                } catch (Exception e) {
                    System.out.println(e);
                }
            }).start();
        }
    }
}
