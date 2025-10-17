import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ResponseBuilder{

    final private List<String> request;

    ResponseBuilder(List<String> req){
        this.request = req;
    }

    public boolean isKeepAlive(){
        int ct = 0;
        for(String token : request){
            if(token.equals("Connection:") && request.get(ct+1).equals("keep-alive")){
                return true;
            }
            ct = ct + 1;
        }
        return false;
    }

    public String readFile(File myFile) throws FileNotFoundException{
        Scanner myScan = new Scanner(myFile);
        String data = "";
        while (myScan.hasNextLine()){
            data = data + myScan.nextLine();
        }
        myScan.close();
        return data;
    }

    public String getPath(String reqpath, String dir) throws FileNotFoundException {
        String path;
        if(reqpath.equals("/")){
            path = dir + "/index.html";
        }
        else {
            path = dir + reqpath;
        }

        File file = new File(path);
        if(file.exists() && !file.isDirectory()){
            return path;
        }
        else{
            if(reqpath.matches(".*\\.css")){
                return "error_files/404.css";
            } else {
                return "error_files/404.html";
            }
        }
    }

    public String getContentType(String reqpath){
        if(reqpath.matches(".*\\.html")){
            return "Content-Type: text/html; charset=UTF-8";
        }
        else if (reqpath.matches(".*\\.css")) {
            return "Content-Type: text/css; charset=UTF-8";
        }
        else {
            return "Content-Type: text/plain; charset=UTF-8";
        }
    }

    public String buildGetResponse() throws FileNotFoundException, IOException{

        String path = getPath(request.get(1), "html_files");
        File file = new File(path);
        String content = readFile(file);

        String builtHeader = "HTTP/1.1 200 OK\n" + getContentType(path) + "\nContent-Length:";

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