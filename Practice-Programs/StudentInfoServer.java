import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class StudentInfoServer {
    private static final int PORT = 5002;

    public static void main(String[] args) {
        System.out.println("Student Information Server waiting on port " + PORT + "...");
        try (ServerSocket server = new ServerSocket(PORT);
             Socket client = server.accept();
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(client.getInputStream()));
             PrintWriter output = new PrintWriter(client.getOutputStream(), true)) {
            String rollNumber = input.readLine();
            String name = input.readLine();
            String course = input.readLine();
            if (rollNumber == null || name == null || course == null) {
                output.println("ERROR: Incomplete student information received.");
                return;
            }

            System.out.println("Student information received:");
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Name: " + name);
            System.out.println("Course: " + course);

            output.println("Student information received successfully.");
            output.println("Roll Number: " + rollNumber);
            output.println("Name: " + name);
            output.println("Course: " + course);
        } catch (IOException ex) {
            System.out.println("Student information server error: " + ex.getMessage());
        }
    }
}
