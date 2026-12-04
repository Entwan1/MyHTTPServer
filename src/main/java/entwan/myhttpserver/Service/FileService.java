package entwan.myhttpserver.Service;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
import java.util.Optional;

public class FileService {

    public String readFile(File myFile) throws FileNotFoundException {
        Scanner myScan = new Scanner(myFile);
        StringBuilder data = new StringBuilder();
        while (myScan.hasNextLine()){
            data.append(myScan.nextLine());
            if (myScan.hasNextLine()) data.append("\n");
        }
        myScan.close();
        return data.toString();
    }

    public Optional<String> getFileToString(String path) {
        File file = new File(path);
        try {
            return Optional.of(readFile(file));
        }
        catch (FileNotFoundException exception) {
            System.out.println(exception.getMessage());
            return Optional.empty();
        }
    }
}
