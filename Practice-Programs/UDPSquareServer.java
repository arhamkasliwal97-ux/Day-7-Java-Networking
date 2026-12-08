import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class UDPSquareServer {
    private static final int PORT = 6001;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            byte[] buffer = new byte[1024];
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            System.out.println("UDP Square Server waiting on port " + PORT + "...");
            socket.receive(request);

            String message = new String(request.getData(), request.getOffset(),
                    request.getLength(), StandardCharsets.UTF_8).trim();
            String response;
            try {
                BigInteger number = new BigInteger(message);
                response = number.multiply(number).toString();
                System.out.println("Square of " + number + " is " + response);
            } catch (NumberFormatException ex) {
                response = "ERROR: Please send a valid integer.";
            }

            byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
            DatagramPacket reply = new DatagramPacket(responseBytes, responseBytes.length,
                    request.getAddress(), request.getPort());
            socket.send(reply);
        } catch (Exception ex) {
            System.out.println("UDP square server error: " + ex.getMessage());
        }
    }
}
