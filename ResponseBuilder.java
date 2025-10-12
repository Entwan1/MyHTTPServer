import java.util.List;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ResponseBuilder{

    final private List<String> request;

    ResponseBuilder(List<String> req){
        this.request = req;
    }

    public String buildBasicGetResponse(){
        String response = "HTTP/1.1 200 OK\nContent-Type: text/html\nContent-Length:46\n\n<!DOCTYPE html><html><h1>Gros caca</h1></html>";
        return response;
    }

    public String buildGetResponse() throws FileNotFoundException, IOException{
        //String path = "html_files" + request.get(1);
        String path = "html_files/index.html";
        System.out.println(path);
        FileManager fileManager = new FileManager(path);
        String content = fileManager.getFile();
        String builtHeader = "HTTP/1.1 200 OK\nContent-Type: text/html\nContent-Length:";

        String response = builtHeader + content.length() + "\n\n" + content;
        return response;
    }
    
    public String build() throws IOException{
        System.out.println(request);
        if(request.get(0).equals("GET")){
            return buildGetResponse();
        }
        else {
            System.err.println("Erreur de réception de la requête");
            return null;
        }
    }
}