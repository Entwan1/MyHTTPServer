package entwan.myhttpserver.Models;
import entwan.myhttpserver.Enums.HttpMethod;

public class Request {
    private HttpMethod httpMethod;
    private String requestedPath;
    private String httpVersion;
    private boolean isKeepAlive = false;


    public Request() {
    }

    public void setHttpMethod(HttpMethod httpMethod){
        this.httpMethod = httpMethod;
    }

    public void setRequestedPath(String path){
        this.requestedPath = path;
    }

    public void setHttpVersion(String version) {
        this.httpVersion = version;
    }

    public void setIsKeepAlive(Boolean isKeepAlive){
        this.isKeepAlive = isKeepAlive;
    }

    public HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    public String getRequestedPath() {
        return this.requestedPath;
    }

    public String getHttpVersion() {
        return this.httpVersion;
    }

    public boolean getIsKeepAlive(){
        return this.isKeepAlive;
    }
}
