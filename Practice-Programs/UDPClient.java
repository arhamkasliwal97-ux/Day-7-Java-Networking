import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UDPClient {
    public static void main(String[] args) {
        final int port = 6000;
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(5000);
            InetAddress address = InetAddress.getByName("localhost");

            byte[] message = "Hello Server!".getBytes(StandardCharsets.UTF_8);
            DatagramPacket request = new DatagramPacket(message, message.length, address, port);
            socket.send(request);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String reply = new String(response.getData(), response.getOffset(),
                    response.getLength(), StandardCharsets.UTF_8);
            System.out.println("Server says: " + reply);
        } catch (Exception e) {
            System.out.println("UDP client error. Start UDPServer first.");
            System.out.println(e.getMessage());
        }
    }
}
