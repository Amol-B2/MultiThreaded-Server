import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server1 {

    // Consumer logic: read a file and send to client
    public void handleClient(Socket clientSocket) {
        try (
                Socket client = clientSocket;
                PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                BufferedReader fileReader = new BufferedReader(
                        new FileReader("src/data.txt"));
        ) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                out.println(line);
            }
            System.out.println("File sent to client: " + client.getInetAddress());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int port = 8010;
        Server1 server = new Server1();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            ExecutorService executor = Executors.newFixedThreadPool(5);
            System.out.println("Server is listening on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                executor.submit(() -> server.handleClient(clientSocket));
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}