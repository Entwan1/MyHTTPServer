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

        while(!server.isClosed()){
            System.out.println("Waiting for connection");
            Socket connection = server.accept();
            System.out.println("connection received from : " + connection.getInetAddress().getHostName());
            
            InputStream inStream = connection.getInputStream();
            OutputStream outStream = connection.getOutputStream();
            
            RequestParser parser = new RequestParser(inStream);
            
            boolean keepAlive = true;
            while(keepAlive){
                ResponseBuilder builder = new ResponseBuilder(parser.parse());
                keepAlive = builder.isKeepAlive();
                String response = builder.build();

                outStream.write(response.getBytes(Charset.forName("UTF-8")));
                System.out.println("la réponse envoyé :\n" + response);
            }
        }
        server.close();
    }

    public static void main(String[] args) throws IOException {
        HTTPServer server = new HTTPServer(8080);
        server.start();
    }
} 