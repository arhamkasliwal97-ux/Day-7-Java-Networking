import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class URLConnectionDemo {
    public static void main(String[] args) {
        String address = "https://example.com";
        try {
            URL url = new URL(address);
            URLConnection connection = url.openConnection();
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(8000);

            System.out.println("URL: " + address);
            System.out.println("Content Type: " + connection.getContentType());
            System.out.println("Content Length: " + connection.getContentLengthLong());
            System.out.println("\n--- First lines of page content ---");

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {
                String line;
                int count = 0;
                while ((line = reader.readLine()) != null && count < 12) {
                    System.out.println(line);
                    count++;
                }
            }
        } catch (Exception e) {
            System.out.println("Could not read the web page. Check Internet.");
            System.out.println(e.getMessage());
        }
    }
}
