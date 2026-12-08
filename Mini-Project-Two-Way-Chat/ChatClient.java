import java.awt.BorderLayout;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.*;

public class ChatClient {
    private static final int PORT = 7000;

    private final String serverHost;
    private final JFrame frame = new JFrame("MSME Pulse • Networking Chat Client");
    private final JTextArea chatArea = new JTextArea();
    private final JTextField messageField = new JTextField();
    private PrintWriter out;

    private ChatClient(String serverHost) {
        this.serverHost = serverHost;
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(560, 470);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new java.awt.Color(244, 247, 252));

        JLabel header = new JLabel("  JAVA NETWORKING  /  CLIENT", SwingConstants.LEFT);
        header.setOpaque(true);
        header.setBackground(new java.awt.Color(25, 48, 86));
        header.setForeground(java.awt.Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(16, 12, 16, 12));

        chatArea.setEditable(false);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JButton send = new JButton("Send");
        send.setBackground(new java.awt.Color(36, 99, 170));
        send.setForeground(java.awt.Color.WHITE);
        send.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);

        frame.add(header, BorderLayout.NORTH);
        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        if (!message.isEmpty() && out != null) {
            out.println(message);
            chatArea.append("You (Client): " + message + "\n");
            messageField.setText("");
        }
    }

    private void start() {
        new Thread(() -> {
            try (Socket socket = new Socket(serverHost, PORT);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                out = new PrintWriter(socket.getOutputStream(), true);
                append("Connected to " + serverHost + ":" + PORT + ". You can start chatting.");
                String line;
                while ((line = in.readLine()) != null) {
                    if (line.equalsIgnoreCase("/quit")) break;
                    append("Server: " + line);
                }
                append("Server disconnected.");
            } catch (IOException ex) {
                append("Connection failed to " + serverHost + ":" + PORT
                        + ". Check the server IP, network, and firewall. " + ex.getMessage());
            }
        }, "chat-client").start();
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> chatArea.append(text + "\n"));
    }

    public static void main(String[] args) {
        if (args.length > 1) {
            System.out.println("Usage: java ChatClient [server-ip-or-hostname]");
            return;
        }

        String serverHost = args.length == 1 ? args[0].trim() : "localhost";
        if (serverHost.isEmpty()) {
            System.out.println("Server IP or hostname cannot be empty.");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            ChatClient app = new ChatClient(serverHost);
            app.start();
        });
    }
}
