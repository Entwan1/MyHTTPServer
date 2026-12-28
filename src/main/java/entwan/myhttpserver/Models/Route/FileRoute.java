
package entwan.myhttpserver.Models.Route;

public class FileRoute extends Route {
    private String filePath;

    public FileRoute(String reqPath, String filePath) {
        super(reqPath);
        this.filePath = filePath;
    }

    public String getFilePath(){
        return this.filePath;
    }
}
