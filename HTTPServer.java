import java.net.*;
import java.io.*;

public class HTTPServer {
    
    private final int port;

    public HTTPServer(int port) throws IOException{
        this.port = port;
    }

    public void start() throws IOException{
        ServerSocket server  = new ServerSocket(port);
        System.out.println("Waiting for connection");

        Socket connection = server.accept();
        System.out.println("connection received from : " + connection.getInetAddress().getHostName());
        
        InputStream inStream = connection.getInputStream();
        System.out.println("############################");
        
        RequestParser parser = new RequestParser(inStream);
        parser.parse();
        // ajQFC2#cVPyUT@8GxS$DPi

        /*
        OutputStream outStream = connection.getOutputStream();
        
        outStream.write(streamToBytes(basicResponse()));
        System.out.println("la réponse envoyé :" + basicResponse());*/

        server.close();
    }

    public static void main(String[] args) throws IOException {
        HTTPServer server = new HTTPServer(8080);
        server.start();
    }
}