import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {
    private final String path;

    FileManager(String p){
        this.path = p;
    }

    public String getFile() throws IOException{
        
        Path chemin = Path.of(path);
        String contenu = Files.readString(chemin);
        System.out.println(contenu);
        return contenu;
    }
}
