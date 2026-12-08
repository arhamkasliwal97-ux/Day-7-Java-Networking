import java.awt.BorderLayout;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.*;

public class ChatServer {
    private static final int PORT = 7000;

    private final JFrame frame = new JFrame("MSME Pulse • Networking Chat Server");
    private final JTextArea chatArea = new JTextArea();
    private final JTextField messageField = new JTextField();
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();
    private final AtomicInteger nextClientId = new AtomicInteger(1);

    private ChatServer() {
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(560, 470);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new java.awt.Color(244, 247, 252));

        JLabel header = new JLabel("  JAVA NETWORKING  /  SERVER", SwingConstants.LEFT);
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
        if (!message.isEmpty()) {
            String serverMessage = "Server: " + message;
            append(serverMessage);
            broadcast(serverMessage, null);
            messageField.setText("");
        }
    }

    private void start() {
        Thread acceptThread = new Thread(() -> {
            try (ServerSocket server = new ServerSocket(PORT)) {
                append("Server started. Waiting for clients on port " + PORT + "...");
                while (true) {
                    Socket socket = server.accept();
                    ClientHandler client = new ClientHandler(
                            socket, "Client-" + nextClientId.getAndIncrement());
                    clients.add(client);
                    new Thread(client, "chat-" + client.name).start();
                }
            } catch (IOException ex) {
                append("Server error: " + ex.getMessage());
            }
        }, "chat-server");
        acceptThread.setDaemon(true);
        acceptThread.start();
    }

    private void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.send(message);
            }
        }
    }

    private void append(String text) {
        SwingUtilities.invokeLater(() -> chatArea.append(text + "\n"));
    }

    private final class ClientHandler implements Runnable {
        private final Socket socket;
        private final String name;
        private volatile PrintWriter output;

        private ClientHandler(Socket socket, String name) {
            this.socket = socket;
            this.name = name;
        }

        @Override
        public void run() {
            try (Socket clientSocket = socket;
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(clientSocket.getInputStream()))) {
                output = new PrintWriter(clientSocket.getOutputStream(), true);
                append(name + " connected.");

                String message;
                while ((message = input.readLine()) != null) {
                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }
                    String chatMessage = name + ": " + message;
                    append(chatMessage);
                    broadcast(chatMessage, this);
                }
            } catch (IOException ex) {
                append(name + " connection error: " + ex.getMessage());
            } finally {
                clients.remove(this);
                append(name + " disconnected.");
            }
        }

        private void send(String message) {
            PrintWriter writer = output;
            if (writer != null) {
                writer.println(message);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatServer app = new ChatServer();
            app.start();
        });
    }
}
