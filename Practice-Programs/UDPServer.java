import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UDPServer {
    public static void main(String[] args) {
        final int port = 6000;
        try (DatagramSocket socket = new DatagramSocket(port)) {
            byte[] buffer = new byte[1024];
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            System.out.println("UDP Server Waiting on port " + port + "...");
            socket.receive(request);

            String message = new String(request.getData(), request.getOffset(),
                    request.getLength(), StandardCharsets.UTF_8);
            System.out.println("Client says: " + message);

            String reply = "Hello Client!";
            byte[] replyBytes = reply.getBytes(StandardCharsets.UTF_8);
            DatagramPacket response = new DatagramPacket(replyBytes, replyBytes.length,
                    request.getAddress(), request.getPort());
            socket.send(response);
            System.out.println("Reply sent.");
        } catch (Exception e) {
            System.out.println("UDP server error: " + e.getMessage());
        }
    }
}
