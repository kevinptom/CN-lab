import java.net.*;

public class TimeClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        byte[] data = "TIME".getBytes();

        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket request = new DatagramPacket(
            data, data.length, ip, 5000);

        ds.send(request);

        System.out.println("Time request sent...");

        byte[] receiveData = new byte[1024];

        DatagramPacket response = new DatagramPacket(
            receiveData, receiveData.length);

        ds.receive(response);

        String time = new String(
            response.getData(), 0, response.getLength());

        System.out.println("Server Time: " + time);

        ds.close();
    }
}
