package entwan.myhttpserver.Models.Route;

public abstract class Route {
    private String reqPath;

    public Route(String reqPath) {
        this.reqPath = reqPath;
    }

    public String getPath() {
        return reqPath;
    }
}
