package entwan.myhttpserver.Service;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;

import entwan.myhttpserver.Models.Route.Route;
import entwan.myhttpserver.Constants.FileConstants;
import entwan.myhttpserver.Models.Route.FileRoute;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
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

    public Map<String, Route> addAllFilesFromDir(String basePath, String absolutePath, Map<String, Route> pathMap) {

        File[] files = new File(absolutePath).listFiles();
        for (File file : files){
            String pathOfCurrent = String.format("%s/%s", basePath, file.getName());
            String newAbsolutePath = file.getAbsolutePath();
            if (file.isDirectory()){
                addAllFilesFromDir(pathOfCurrent, newAbsolutePath, pathMap);
            }
            if (file.getName().equals(FileConstants.DEFAULT_FILE)){
                String rootPath = String.format("%s/", basePath);
                pathMap.put(rootPath, new FileRoute(rootPath, newAbsolutePath));
            }
            pathMap.put(pathOfCurrent, new FileRoute(pathOfCurrent, newAbsolutePath));
            log.info("File added to the routes : {}", pathOfCurrent);
        }
        return pathMap;
    }
}