package entwan.myhttpserver;

import entwan.myhttpserver.Service.FileService;
import entwan.myhttpserver.Models.Route.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Router {

    private FileService fileService;

    private Configuration conf;

    private Map<String, Route> availableRoutes;

    public Router(FileService fileService, Configuration conf) {
        this.fileService = fileService;
        this.conf = conf;
        this.availableRoutes = getAllAvailableRoutes();
    }

    public Optional<Route> getRouteIfAccessible(String reqPath) {
        Route route = availableRoutes.get(reqPath);
        if (route == null) {
            return Optional.empty();
        }
        return Optional.of(route);
    }

    private Map<String, Route> getAllAvailableRoutes(){
        Map<String, Route> availableRoutes = new HashMap<String, Route>();
        availableRoutes = fileService.addAllFilesFromDir("", conf.getRoot(), availableRoutes);
        availableRoutes = fileService.addAllFilesFromDir("", conf.getErrorDir(), availableRoutes);
        return availableRoutes;
    }
}
