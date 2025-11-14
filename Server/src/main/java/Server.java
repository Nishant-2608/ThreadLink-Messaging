import java.io.*;
import java.net.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Server {

    // Connected user list: nickname -> writer
    private static final ConcurrentMap<String, PrintWriter> clients = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        int port = 12345;

        System.out.println("ThreadLink Messaging Server started on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New connection: " + clientSocket.getRemoteSocketAddress());

                // Start a handler thread for this client
                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (IOException e) {
            System.err.println("Server ERROR: " + e.getMessage());
        }
    }


    // -------------------------
    // Broadcast message to all
    // -------------------------
    public static void broadcast(String sender, String message) {
        String fullMessage = "[" + sender + "]: " + message;

        for (PrintWriter writer : clients.values()) {
            writer.println(fullMessage);
            writer.flush();
        }
    }

    // -------------------------
    // Send private message
    // -------------------------
    public static void privateMessage(String from, String to, String msg) {
        PrintWriter writer = clients.get(to);

        if (writer != null) {
            writer.println("[PM from " + from + "]: " + msg);
            writer.flush();
        }
    }


    // ==========================================================================================
    // ClientHandler class — handles one connected client
    // ==========================================================================================
    static class ClientHandler implements Runnable {

        private final Socket socket;
        private String nickname;
        private PrintWriter out;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {

            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), java.nio.charset.StandardCharsets.UTF_8));
            ) {
                out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), java.nio.charset.StandardCharsets.UTF_8), true);

                out.println("Welcome to ThreadLink Messaging!");
                out.println("Please set your nickname using: /nick YourName");

                String line;

                while ((line = in.readLine()) != null) {
                    line = line.trim();

                    // ------------------
                    // COMMAND: nickname
                    // ------------------
                    if (line.startsWith("/nick ")) {
                        handleNickname(line.substring(6).trim());
                        continue;
                    }

                    // ------------------
                    // COMMAND: list users
                    // ------------------
                    if (line.equalsIgnoreCase("/list")) {
                        out.println("Connected users: " + clients.keySet());
                        continue;
                    }

                    // ------------------
                    // COMMAND: private msg
                    // /pm user message
                    // ------------------
                    if (line.startsWith("/pm ")) {
                        String[] parts = line.split(" ", 3);
                        if (parts.length < 3) {
                            out.println("Usage: /pm <user> <message>");
                        } else {
                            String target = parts[1];
                            String msg = parts[2];

                            if (!clients.containsKey(target)) {
                                out.println("User not found: " + target);
                            } else {
                                Server.privateMessage(nickname, target, msg);
                                out.println("[PM to " + target + "]: " + msg);
                            }
                        }
                        continue;
                    }

                    // ------------------
                    // COMMAND: quit
                    // ------------------
                    if (line.equalsIgnoreCase("/quit")) {
                        out.println("Goodbye!");
                        break;
                    }

                    // ------------------
                    // Regular message (broadcast)
                    // ------------------
                    if (nickname != null) {
                        Server.broadcast(nickname, line);
                    } else {
                        out.println("Set nickname first: /nick YourName");
                    }
                }

            } catch (IOException e) {
                System.err.println("Client disconnected abruptly.");
            } finally {
                disconnectClient();
            }
        }


        // Handle nickname assignment
        private void handleNickname(String newNick) {
            if (newNick.isEmpty()) {
                out.println("Nickname cannot be empty.");
                return;
            }

            if (clients.containsKey(newNick)) {
                out.println("Nickname already in use.");
                return;
            }

            // Remove old nick if existed
            if (nickname != null) {
                clients.remove(nickname);
            }

            nickname = newNick;
            clients.put(nickname, out);

            Server.broadcast("SERVER", nickname + " joined the chat!");
            out.println("Nickname set to: " + nickname);
        }


        // Cleanup when client leaves
        private void disconnectClient() {
            try {
                if (nickname != null) {
                    clients.remove(nickname);
                    Server.broadcast("SERVER", nickname + " left the chat.");
                }
                socket.close();
            } catch (IOException ignored) {}
        }
    }
}
