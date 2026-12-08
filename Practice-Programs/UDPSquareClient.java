import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UDPSquareClient {
    private static final int PORT = 6001;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            String number = scanner.nextLine().trim();
            byte[] requestBytes = number.getBytes(StandardCharsets.UTF_8);
            InetAddress address = InetAddress.getByName("localhost");

            try (DatagramSocket socket = new DatagramSocket()) {
                socket.setSoTimeout(5000);
                DatagramPacket request = new DatagramPacket(requestBytes, requestBytes.length,
                        address, PORT);
                socket.send(request);

                byte[] buffer = new byte[1024];
                DatagramPacket response = new DatagramPacket(buffer, buffer.length);
                socket.receive(response);
                String result = new String(response.getData(), response.getOffset(),
                        response.getLength(), StandardCharsets.UTF_8);
                System.out.println("Server result: " + result);
            }
        } catch (Exception ex) {
            System.out.println("UDP square client error. Start UDPSquareServer first.");
            System.out.println(ex.getMessage());
        }
    }
}
