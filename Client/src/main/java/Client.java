import java.io.*;
import java.net.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {

    public static void main(String[] args) {

        String host = "localhost";  // Replace with server IP address 192.168.x.x
        int port = 12345;

        try (Socket socket = new Socket(host, port)) {

            System.out.println("Connected to ThreadLink Messaging Server");

            BufferedReader serverIn = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), "UTF-8")
            );

            PrintWriter serverOut = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true
            );

            // Listen to server in a separate thread
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.submit(() -> {
                try {
                    String msg;
                    while ((msg = serverIn.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed by server.");
                }
            });

            // Read user input and send to server
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));

            String line;
            while ((line = userInput.readLine()) != null) {

                serverOut.println(line);

                if (line.equalsIgnoreCase("/quit")) {
                    break;
                }
            }

            executor.shutdownNow();

        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
        }

    }
}
