import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TCPCalculatorClient {
    private static final int PORT = 5001;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            String firstNumber = scanner.nextLine().trim();
            System.out.print("Enter the second number: ");
            String secondNumber = scanner.nextLine().trim();

            try (Socket socket = new Socket("localhost", PORT);
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()))) {
                output.println(firstNumber);
                output.println(secondNumber);
                System.out.println("Server result: " + input.readLine());
            }
        } catch (Exception ex) {
            System.out.println("TCP calculator client error. Start TCPCalculatorServer first.");
            System.out.println(ex.getMessage());
        }
    }
}
