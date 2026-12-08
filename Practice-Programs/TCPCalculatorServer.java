import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPCalculatorServer {
    private static final int PORT = 5001;

    public static void main(String[] args) {
        System.out.println("TCP Calculator Server waiting on port " + PORT + "...");
        try (ServerSocket server = new ServerSocket(PORT);
             Socket client = server.accept();
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(client.getInputStream()));
             PrintWriter output = new PrintWriter(client.getOutputStream(), true)) {
            System.out.println("Client connected.");

            String firstNumber = input.readLine();
            String secondNumber = input.readLine();
            if (firstNumber == null || secondNumber == null) {
                output.println("ERROR: Two numbers are required.");
                return;
            }

            try {
                BigDecimal sum = new BigDecimal(firstNumber.trim())
                        .add(new BigDecimal(secondNumber.trim()));
                String result = sum.stripTrailingZeros().toPlainString();
                output.println(result);
                System.out.println("Sum: " + result);
            } catch (NumberFormatException ex) {
                output.println("ERROR: Please send valid numbers.");
            }
        } catch (IOException ex) {
            System.out.println("TCP calculator server error: " + ex.getMessage());
        }
    }
}
