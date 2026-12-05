package entwan.myhttpserver.Service;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class FileService {

    private static final Logger log =  LoggerFactory.getLogger(FileService.class);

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
            log.warn(exception.getMessage());
            return Optional.empty();
        }
    }
}
