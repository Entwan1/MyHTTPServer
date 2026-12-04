package entwan.myhttpserver;
import java.net.*;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public class HTTPServer {

    private final Configuration conf;
    private final Logger logger;

    public HTTPServer() throws IOException {
        this.logger = Logger.getLogger("app_logger");
        this.conf = new Configuration();
    }

    public void start() throws IOException {
        ServerSocket server = new ServerSocket(conf.getPort());
        int connectionCtr = 0;
        ExecutorService pool = Executors.newFixedThreadPool(conf.getMaxConnections());
        
        while (!server.isClosed()) {
            Socket new_client = server.accept();
            connectionCtr += 1;
            System.out.println("A connection has been accepted, number of connections:" + connectionCtr);
            pool.execute(() -> new Connection(new_client, this.conf));
        }

        server.close();
    }
    public static void main(String[] args) throws IOException, Exception {
        HTTPServer server = new HTTPServer();
        server.start();
    }
}