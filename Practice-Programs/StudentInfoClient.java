import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class StudentInfoClient {
    private static final int PORT = 5002;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter roll number: ");
            String rollNumber = scanner.nextLine().trim();
            System.out.print("Enter student name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter course: ");
            String course = scanner.nextLine().trim();

            try (Socket socket = new Socket("localhost", PORT);
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()))) {
                output.println(rollNumber);
                output.println(name);
                output.println(course);

                String response;
                while ((response = input.readLine()) != null) {
                    System.out.println("Server: " + response);
                }
            }
        } catch (Exception ex) {
            System.out.println("Student information client error. Start StudentInfoServer first.");
            System.out.println(ex.getMessage());
        }
    }
}
