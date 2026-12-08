import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        final String host = "localhost";
        final int port = 5000;
        try (Socket socket = new Socket(host, port);
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {

            output.println("Hello Server!");
            System.out.println("Server says: " + input.readLine());
        } catch (Exception e) {
            System.out.println("TCP client error. Start TCPServer first.");
            System.out.println(e.getMessage());
        }
    }
}
