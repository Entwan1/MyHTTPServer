import java.net.*;
import java.time.LocalTime;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public class HTTPServer {

    private final int port;
    private final Logger logger;

    public HTTPServer(int port) throws IOException {
        this.port = port;
        this.logger = Logger.getLogger("app_logger");
    }

    public void start() throws IOException, Exception {
        ServerSocket server = new ServerSocket(port);
        int connectionCtr = 0;
        ExecutorService pool = Executors.newFixedThreadPool(10);
        
        while (!server.isClosed()) {
            Socket new_client = server.accept();
            connectionCtr += 1;
            System.out.println("A connection has been accepted, number of connections:" + connectionCtr);
            pool.execute(() -> new Connection(new_client));
        }

        server.close();
    }
    public static void main(String[] args) throws IOException, Exception {
        HTTPServer server = new HTTPServer(8080);
        server.start();
    }
}