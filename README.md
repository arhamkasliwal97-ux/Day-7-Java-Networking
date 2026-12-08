# Day 7 – Java Networking

## Contents
- `Practice-Programs/`: Eight original standalone programs plus three added client-server exercises.
- `Mini-Project-Two-Way-Chat/`: A multi-client TCP chat application with Swing GUI.
- No Maven, MySQL, or Tomcat is required. Use the JDK already installed on your Windows PC.

## Requirements
- JDK (JDK 21+ recommended; JDK 25 is fine)
- VS Code (or Command Prompt)
- Internet for `InetAddressDemo` (DNS lookup) and `URLConnectionDemo` (web connection)
- Localhost TCP/UDP demos do not need Internet.

## Run practice programs in VS Code
1. Open the `JavaNetworking_Day7` folder in VS Code.
2. Open Terminal and change to the practice folder:
   `cd Practice-Programs`
3. Compile a program, then run it. Example:
   `javac InetAddressDemo.java`
   `java InetAddressDemo`

Repeat with the matching filename/class name:
- `javac URLDemo.java` then `java URLDemo`
- `javac URLConnectionDemo.java` then `java URLConnectionDemo`
- `javac NetworkDemo.java` then `java NetworkDemo`

### TCP demo (two terminals)
Terminal 1:
`cd Practice-Programs`
`javac TCPServer.java`
`java TCPServer`

Terminal 2:
`cd Practice-Programs`
`javac TCPClient.java`
`java TCPClient`

Start the server before the client. The server accepts one client and exits after the exchange.

### UDP demo (two terminals)
Terminal 1:
`cd Practice-Programs`
`javac UDPServer.java`
`java UDPServer`

Terminal 2:
`cd Practice-Programs`
`javac UDPClient.java`
`java UDPClient`

Start the server before the client.

## Additional Exercises
These three client-server exercises use ports separate from the original TCP and UDP demos.

### TCP Calculator (port 5001)
Terminal 1:
`cd Practice-Programs`
`java TCPCalculatorServer`

Terminal 2:
`cd Practice-Programs`
`java TCPCalculatorClient`

The client asks for two numbers and displays their sum. Compile both first with `javac TCPCalculatorServer.java TCPCalculatorClient.java`.

### UDP Square Calculator (port 6001)
Terminal 1:
`cd Practice-Programs`
`java UDPSquareServer`

Terminal 2:
`cd Practice-Programs`
`java UDPSquareClient`

The client sends an integer and displays its square. Compile both first with `javac UDPSquareServer.java UDPSquareClient.java`.

### Student Information System (port 5002)
Terminal 1:
`cd Practice-Programs`
`java StudentInfoServer`

Terminal 2:
`cd Practice-Programs`
`java StudentInfoClient`

The client sends a student's roll number, name, and course; the server displays and acknowledges the received details. Compile both first with `javac StudentInfoServer.java StudentInfoClient.java`.

## Mini Project – Multi-Client Two-Way Java Chat
The TCP chat uses Swing windows and supports multiple clients connected to one server. The server relays each client's messages to the other connected clients, and server messages go to all connected clients. The server accepts connections on all network interfaces on port `7000`.

1. In terminal 1:
   `cd Mini-Project-Two-Way-Chat`
   `javac ChatServer.java ChatClient.java`
   `java ChatServer`
2. In each of two or more other terminals:
   `cd Mini-Project-Two-Way-Chat`
   `java ChatClient`
3. Type messages and press Enter or click Send. The server assigns client names such as `Client-1`.

By default, `ChatClient` connects to `localhost`, which is suitable when everything runs on one computer.

### Connect computers on the same Wi-Fi/LAN
1. Choose one computer to host the chat and start `ChatServer` on it.
2. On the host, run `ipconfig` and note the IPv4 Address for its Wi-Fi or Ethernet adapter (for example, `192.168.1.23`). Do not use `127.0.0.1`; that address only points back to the same computer.
3. On each other computer, open the project folder in a terminal and run `java ChatClient <server-ip>`, replacing `<server-ip>` with the host's IPv4 address. For example: `java ChatClient 192.168.1.23`. Or, with the batch file, run `run-client.bat 192.168.1.23`.
4. If Windows Firewall prompts on the host, allow Java on private networks. If connections are blocked, allow inbound TCP port `7000` on the host's private network.

All computers must be on the same reachable LAN/Wi-Fi for these private IP addresses to work. One computer runs the server; clients connect to that computer's IP. To switch who hosts, stop the current server and start it on the other computer, then have clients use that computer's IP. Close a client window to disconnect that client; close the server window to stop the server.

## Concepts demonstrated
- `InetAddress`: hostname and IP address lookup.
- `URL`: URL components such as protocol, host, path and query.
- `URLConnection`: opening a connection and reading page metadata/content.
- TCP: connection-oriented client/server communication using sockets and streams.
- UDP: datagram-based message exchange.
- TCP calculator, UDP square calculator, and student information exchange.
- Mini project: multi-client TCP chat with a simple GUI.

## Troubleshooting
- `javac is not recognized`: confirm JDK is installed and PATH is configured; restart VS Code after PATH changes.
- `UnknownHostException`: check Internet and DNS.
- `Connection refused`: start the server first and confirm both programs use the same port.
- `Address already in use`: close an older server process or wait for it to stop.
- `ClassNotFoundException`: run Java from the folder containing the compiled class.
