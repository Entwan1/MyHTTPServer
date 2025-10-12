import java.net.*;
import java.nio.charset.Charset;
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
        OutputStream outStream = connection.getOutputStream();
        System.out.println("############################");
        
        RequestParser parser = new RequestParser(inStream);

        ResponseBuilder builder = new ResponseBuilder(parser.parse());
        String response = builder.build();
        outStream.write(response.getBytes(Charset.forName("UTF-8")));
        System.out.println("la réponse envoyé :" + response);

        server.close();
    }

    public static void main(String[] args) throws IOException {
        HTTPServer server = new HTTPServer(8080);
        server.start();
    }
} 