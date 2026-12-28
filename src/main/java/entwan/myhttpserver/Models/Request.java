package entwan.myhttpserver.Models;

import entwan.myhttpserver.Enums.HttpMethod;
import entwan.myhttpserver.Enums.FileType;

public class Request {
    private HttpMethod httpMethod;
    private String requestedPath;
    private String httpVersion;
    private boolean isKeepAlive = false;
    private FileType fileType;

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

    public void setFileType(FileType fileType){
        this.fileType = fileType;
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

    public boolean isKeepAlive(){
        return this.isKeepAlive;
    }

    public FileType getFileType(){
        return this.fileType;
    }
}
