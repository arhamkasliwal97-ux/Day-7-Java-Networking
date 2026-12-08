import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        final int port = 5000;
        System.out.println("TCP Server starting on port " + port + "...");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server waiting for client...");
            try (Socket socket = serverSocket.accept();
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()));
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {

                System.out.println("Client connected!");
                String message = input.readLine();
                System.out.println("Client says: " + message);
                output.println("Hello Client! Message received.");
            }
            System.out.println("Server stopped.");
        } catch (Exception e) {
            System.out.println("TCP server error: " + e.getMessage());
        }
    }
}
