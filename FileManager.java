import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;

public class FileManager {
    private final String dir;

    FileManager(String d){
        this.dir = d;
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

    public String getFile(String requestPath) throws FileNotFoundException{
        
        String pathToFileNotFind = "error_files/404.html";
        String path;
        if(requestPath.equals("/")){
            path = dir + "/index.html";
        } else {
            path = dir + requestPath;
        }
        File file = new File(path);

        if(file.exists() && !file.isDirectory()){
            return readFile(file);
        }
        else{
            File fileNotFind = new File(pathToFileNotFind);
            return readFile(fileNotFind);
        }
    }
}
