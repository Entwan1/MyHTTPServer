package entwan.myhttpserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import entwan.myhttpserver.Service.FileService;

import java.net.*;
import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HTTPServer {

    private final Configuration conf;
    private final Router router;
    private final FileService fileService;

    // rappel: trace < debug < info < warn < error
    private static final Logger log = LoggerFactory.getLogger(HTTPServer.class);

    public HTTPServer() throws IOException {
        this.conf = new Configuration();
        this.fileService = new FileService();
        this.router = new Router(fileService, conf);
    }

    public void start() throws IOException {
        ServerSocket server = new ServerSocket(conf.getPort());
        int connectionCtr = 0;
        ExecutorService pool = Executors.newFixedThreadPool(conf.getMaxConnections());
        
        while (!server.isClosed()) {
            Socket new_client = server.accept();
            connectionCtr += 1;
            log.info("A connection has been accepted, number of connections : {}", connectionCtr);
            pool.execute(() -> new Connection (
                this.conf, 
                this.router,
                this.fileService,
                new_client
            ));
            connectionCtr -= 1;
        }
        server.close();
    }
    public static void main(String[] args) throws IOException, Exception {
        HTTPServer server = new HTTPServer();
        server.start();
    }
}